//! The GPU state mod handles resolve against, shareable apart from the [`Renderer`].
//!
//! `Game::render` takes the renderer out of the game while it draws, and the mod hooks that fire
//! during the draw still create, write, resize and resolve meshes, uniform buffers, storage
//! buffers and render targets. They go through a clone of [`ModGpuResources`], whose tables are
//! shared with the renderer that made it.

use super::mod_meshes::{ModMeshes, ResolvedMeshDraw};
use super::mod_readback::ModReadbacks;
use super::mod_render_targets::{
    ModRenderTargets, ResolvedOffscreenTarget, TargetMips, probe_render_capabilities,
};
use super::mod_storage::{ModStorageBuffers, ResolvedStorageRange};
use super::mod_uniforms::{
    ATLAS_VIEW_ID, DYNAMIC_VIEW_ID_BIT, LIGHTMAP_VIEW_ID, ModUniformBuffers,
};
use mod_api::{
    BufferError, Identifier, MeshDescriptor, MeshDraw, MeshError, MeshRef, PipelineDrawError,
    PrimitiveTopology, ReadbackTicket, RenderCapabilities, RenderTargetDescriptor,
    RenderTargetError, RenderTargetRef, StorageBufferDescriptor, StorageBufferRef,
    StorageBufferSlice, StorageImageAccess, StorageImageBinding, UniformBufferRef, VertexFormat,
};
use std::collections::{BTreeSet, HashSet};
use std::sync::{Arc, Mutex};

/// The renderer's per-frame values a mod hook can read while the renderer is out of the game:
/// the texture views a mod pipeline can bind, the entity batch capacity and whether a `shaders/`
/// pack is loaded. Refreshed when the renderer draws a frame. The world depth is not here: it is
/// replaced with a new view ID (`ModGpuResources::replace_world_depth`).
#[derive(Clone)]
pub(crate) struct ModFrameState {
    pub(crate) entity_atlas: wgpu::TextureView,
    pub(crate) lightmap: wgpu::TextureView,
    pub(crate) entity_quad_capacity: super::EntityQuadCapacity,
    pub(crate) pack_iris: bool,
}

/// A frame-graph problem logged once per reload, keyed by its kind so a cycle can never
/// suppress an undeclared-read warning that shares its labels.
#[derive(PartialEq, Eq, Hash)]
pub(crate) enum FrameGraphWarning {
    /// The pass labels of one detected cycle.
    Cycle(Vec<String>),
    /// A pass (by label) that sampled a transient target it did not declare in its reads.
    UndeclaredTransientRead(String, mod_api::TransientTargetId),
}

/// Handles on the device and the mod tables of one [`Renderer`](super::Renderer); cloning shares
/// them.
///
/// Frame semantics, for mod hooks that run inside `Renderer::render`:
/// - No table lock is held while a `FrameHooks` method runs.
/// - Releasing or resizing removes the entry and drops this table's handle; nothing calls
///   `wgpu::Buffer::destroy` or `wgpu::Texture::destroy`, so wgpu's reference counting keeps
///   what the frame already recorded alive until its submission completes. A resize makes a new
///   resource: draws already recorded keep the old one and later draws use the new one.
/// - Mesh and uniform writes call `Queue::write_buffer`, which lands before the frame's command
///   buffers are submitted: a write from a frame hook applies to the whole frame and the last
///   write wins. Storage buffer writes are queued in call order and applied by
///   `Renderer::render` right after `prepare_render_buffers`; one made later in the frame is
///   applied before the next frame's draws.
#[derive(Clone)]
pub struct ModGpuResources {
    pub(crate) adapter: wgpu::Adapter,
    pub(crate) device: wgpu::Device,
    pub(crate) queue: wgpu::Queue,
    /// Distinct [`FrameGraphWarning`]s already logged once since last reload.
    pub(super) warned_frame_graph: Arc<Mutex<HashSet<FrameGraphWarning>>>,
    render_capabilities: RenderCapabilities,
    max_buffer_size: u64,
    /// Shared with the renderer's lost-device flag so capability reads see live loss.
    device_lost: Arc<std::sync::atomic::AtomicBool>,
    /// Frame-to-frame native section draw controls/snapshot shared across renderer swaps.
    section_draws: Arc<Mutex<SectionDrawShared>>,
    /// Whether a mod asked for the native section draw list snapshot.
    section_draws_wanted: Arc<std::sync::atomic::AtomicBool>,
    /// Retained GPU vertex/index buffers backing [`mod_api::MeshRef`].
    pub(crate) meshes: Arc<Mutex<ModMeshes>>,
    /// Retained GPU uniform buffers backing [`mod_api::UniformBufferRef`] and cached mod textures.
    pub(crate) uniforms: Arc<Mutex<ModUniformBuffers>>,
    /// Retained GPU storage buffers backing [`mod_api::StorageBufferRef`]; they outlive a
    /// same-device resource reload and a world close.
    pub(crate) storage: Arc<Mutex<ModStorageBuffers>>,
    /// Pending readbacks of storage buffers backing [`mod_api::ReadbackTicket`].
    pub(crate) readbacks: Arc<Mutex<ModReadbacks>>,
    /// Mod-owned offscreen GPU render targets backing [`mod_api::RenderTargetRef`].
    pub(crate) render_targets: Arc<Mutex<ModRenderTargets>>,
    /// The mods' dynamic textures, shared with the renderer's HUD.
    dynamic_textures: crate::hud::dynamic_textures::Store,
    frame_views: Arc<Mutex<ModFrameState>>,
    /// The renderer's world depth view and the view ID a bind group built on it is keyed by.
    world_depth: Arc<Mutex<(u64, wgpu::TextureView)>>,
}

/// Shared native section draw state published by the renderer and read by host calls.
#[derive(Default)]
pub(crate) struct SectionDrawShared {
    /// Controls queued while the renderer was out for a frame hook.
    pub(crate) pending: Option<mod_api::SectionDrawControls>,
    /// Last published effective state.
    pub(crate) state: mod_api::SectionDrawState,
    /// Last captured visible native section draw list.
    pub(crate) draws: Vec<mod_api::NativeSectionDraw>,
}

impl ModGpuResources {
    pub(crate) fn new(
        adapter: wgpu::Adapter,
        device: wgpu::Device,
        queue: wgpu::Queue,
        dynamic_textures: crate::hud::dynamic_textures::Store,
        frame_views: ModFrameState,
        world_depth: wgpu::TextureView,
        device_lost: Arc<std::sync::atomic::AtomicBool>,
        previous: Option<&Self>,
    ) -> Self {
        let uniforms: Arc<Mutex<ModUniformBuffers>> = Arc::default();
        let world_depth_id = uniforms
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .alloc_view_id();
        let (section_draws, section_draws_wanted) = previous.map_or_else(
            || {
                (
                    Arc::new(Mutex::new(SectionDrawShared::default())),
                    Arc::new(std::sync::atomic::AtomicBool::new(false)),
                )
            },
            |old| (old.section_draws.clone(), old.section_draws_wanted.clone()),
        );
        Self {
            render_capabilities: probe_render_capabilities(&adapter, &device, device_lost.clone()),
            max_buffer_size: device.limits().max_buffer_size,
            device_lost,
            section_draws,
            section_draws_wanted,
            adapter,
            device,
            queue,
            warned_frame_graph: Arc::default(),
            meshes: Arc::default(),
            uniforms,
            storage: previous.map_or_else(Arc::default, |old| old.storage.clone()),
            readbacks: previous.map_or_else(Arc::default, |old| old.readbacks.clone()),
            render_targets: previous.map_or_else(Arc::default, |old| old.render_targets.clone()),
            dynamic_textures,
            frame_views: Arc::new(Mutex::new(frame_views)),
            world_depth: Arc::new(Mutex::new((world_depth_id, world_depth))),
        }
    }

    /// Whether the active renderer device was lost.
    pub(crate) fn device_lost(&self) -> bool {
        self.device_lost.load(std::sync::atomic::Ordering::Relaxed)
    }

    /// Marks native section draw snapshots as wanted by a mod.
    pub fn request_native_section_draws(&self) {
        self.section_draws_wanted
            .store(true, std::sync::atomic::Ordering::Relaxed);
    }

    /// Whether the renderer should capture the visible native section draw list.
    pub(crate) fn native_section_draws_wanted(&self) -> bool {
        self.section_draws_wanted
            .load(std::sync::atomic::Ordering::Relaxed)
    }

    /// Publishes the effective section draw state, keeping the last draw list.
    pub(crate) fn publish_section_draw_state(&self, state: mod_api::SectionDrawState) {
        self.section_draws
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .state = state;
    }

    /// Publishes the effective state and rebuilds the captured draw list in place.
    #[allow(dead_code)]
    pub(crate) fn publish_section_draw_frame(
        &self,
        state: mod_api::SectionDrawState,
        build: impl FnOnce(&mut Vec<mod_api::NativeSectionDraw>),
    ) {
        let mut shared = self.section_draws.lock().unwrap_or_else(|e| e.into_inner());
        shared.state = state;
        shared.draws.clear();
        build(&mut shared.draws);
    }

    /// Rebuilds the captured native section draw list in place, keeping the state.
    pub(crate) fn publish_section_draws(
        &self,
        build: impl FnOnce(&mut Vec<mod_api::NativeSectionDraw>),
    ) {
        let mut shared = self.section_draws.lock().unwrap_or_else(|e| e.into_inner());
        shared.draws.clear();
        build(&mut shared.draws);
    }

    /// Last published effective section draw state.
    pub fn cached_section_draw_state(&self) -> mod_api::SectionDrawState {
        self.section_draws
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .state
    }

    /// Last captured visible native section draw list.
    pub fn cached_native_section_draws(&self) -> Vec<mod_api::NativeSectionDraw> {
        self.section_draws
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .draws
            .clone()
    }

    /// Queues a control patch for the next frame (renderer out for a hook).
    pub fn queue_section_draw_controls(&self, change: &mod_api::SectionDrawControls) {
        let mut shared = self.section_draws.lock().unwrap_or_else(|e| e.into_inner());
        match &mut shared.pending {
            Some(pending) => pending.merge(change),
            None => shared.pending = Some(*change),
        }
    }

    /// Validates a control patch against the last published state, for a queued patch.
    pub fn validate_section_draw_controls(
        &self,
        change: &mod_api::SectionDrawControls,
    ) -> Result<(), mod_api::SectionDrawError> {
        let state = self.cached_section_draw_state();
        match unsupported_section_draw_feature(&state, change) {
            Some(feature) => Err(mod_api::SectionDrawError::Unsupported(feature)),
            None => Ok(()),
        }
    }

    /// Takes the queued control patch, if any.
    pub(crate) fn take_pending_section_draw_controls(
        &self,
    ) -> Option<mod_api::SectionDrawControls> {
        self.section_draws
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .pending
            .take()
    }

    /// Before publishing a replacement renderer, continue the old handle ID sequences in
    /// any fresh stores. The retired allocations and pending work stay on the old device.
    pub fn continue_ids_from(&self, previous: &Self) {
        carry_counter(&self.meshes, &previous.meshes, |s| &mut s.next_generation);
        carry_counter(&self.uniforms, &previous.uniforms, |s| {
            &mut s.next_generation
        });
        carry_counter(&self.storage, &previous.storage, |s| &mut s.next_generation);
        carry_counter(&self.readbacks, &previous.readbacks, |s| &mut s.next_id);
        carry_counter(&self.render_targets, &previous.render_targets, |s| {
            &mut s.next_generation
        });
    }

    pub(crate) fn set_frame_views(&self, views: ModFrameState) {
        *self.frame_views.lock().unwrap_or_else(|e| e.into_inner()) = views;
    }

    /// The block/item atlas view for `TextureSource::AtlasSprite`.
    pub fn mod_atlas_texture_view(&self) -> (u64, wgpu::TextureView) {
        let views = self.frame_views.lock().unwrap_or_else(|e| e.into_inner());
        (ATLAS_VIEW_ID, views.entity_atlas.clone())
    }

    /// The active lightmap view for `TextureSource::Lightmap`.
    pub fn mod_lightmap_texture_view(&self) -> (u64, wgpu::TextureView) {
        let views = self.frame_views.lock().unwrap_or_else(|e| e.into_inner());
        (LIGHTMAP_VIEW_ID, views.lightmap.clone())
    }

    /// The active world depth view for `TextureSource::WorldDepth`, with the view ID that keys its
    /// bind groups: a new one each time the renderer swaps its world depth
    /// (`Renderer::swap_world_depth`).
    pub fn mod_world_depth_texture_view(&self) -> (u64, wgpu::TextureView) {
        self.world_depth
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .clone()
    }

    /// Makes `view` the world depth under a view ID no earlier view had, so a bind group a mod
    /// pipeline kept for the texture it replaces is not reused for it.
    pub(super) fn replace_world_depth(&self, view: wgpu::TextureView) {
        let id = self
            .uniforms
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .alloc_view_id();
        *self.world_depth.lock().unwrap_or_else(|e| e.into_inner()) = (id, view);
    }

    /// A mod's dynamic texture by its handle, with the revision that keys its bind group.
    pub fn dynamic_texture_view(&self, handle: u64) -> Option<(u64, wgpu::TextureView)> {
        let (view, revision) = self.dynamic_textures.view(handle)?;
        Some((DYNAMIC_VIEW_ID_BIT | revision, view))
    }

    /// The combined entity batch capacity of the renderer's last frame (it depends on whether GPU
    /// entity skinning is on).
    pub fn entity_quad_capacity(&self) -> super::EntityQuadCapacity {
        self.frame_views
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .entity_quad_capacity
    }

    /// Whether a `shaders/` pack (not one of Sunrise's native ones) was loaded at the last frame.
    pub fn pack_iris(&self) -> bool {
        self.frame_views
            .lock()
            .unwrap_or_else(|e| e.into_inner())
            .pack_iris
    }

    /// `device.limits().max_buffer_size`, the bound on every mod buffer.
    pub fn max_buffer_size(&self) -> u64 {
        self.max_buffer_size
    }

    /// The optional device features mods can ask about, read once when the renderer was made.
    pub fn render_capabilities(&self) -> RenderCapabilities {
        let mut caps = self.render_capabilities.clone();
        caps.device_lost = self.device_lost();
        caps
    }

    /// `RenderCapabilities::float32_filterable`, without copying the rest.
    pub fn float32_filterable(&self) -> bool {
        self.render_capabilities.float32_filterable
    }

    /// `RenderCapabilities::multi_draw_indirect_count`, without copying the rest.
    pub fn multi_draw_indirect_count(&self) -> bool {
        self.render_capabilities.multi_draw_indirect_count
    }

    /// The largest inline uniform and texel-buffer payloads a mod's set-1 draw may bind: the
    /// device's `max_uniform_buffer_binding_size` and `max_storage_buffer_binding_size`, each
    /// capped by `max_buffer_size`.
    pub fn mod_binding_limits(&self) -> (u64, u64) {
        let limits = self.device.limits();
        (
            limits
                .max_uniform_buffer_binding_size
                .min(limits.max_buffer_size),
            limits
                .max_storage_buffer_binding_size
                .min(limits.max_buffer_size),
        )
    }
}

/// The first feature requested enabled by `change` that `state` reports unavailable.
pub(crate) fn unsupported_section_draw_feature(
    state: &mod_api::SectionDrawState,
    change: &mod_api::SectionDrawControls,
) -> Option<mod_api::SectionDrawFeature> {
    use mod_api::SectionDrawFeature as F;
    if change.flat_draws == Some(true) && !state.flat_available {
        Some(F::FlatDraws)
    } else if change.indirect_multi_draw == Some(true) && !state.indirect_available {
        Some(F::IndirectMultiDraw)
    } else if change.gpu_culling == Some(true) && !state.gpu_culling_available {
        Some(F::GpuCulling)
    } else if change.occlusion_culling == Some(true) && !state.occlusion_available {
        Some(F::OcclusionCulling)
    } else if change.late_sky == Some(true) && !state.late_sky_available {
        Some(F::LateSky)
    } else if change.static_cutout == Some(true) && !state.static_cutout_available {
        Some(F::StaticCutout)
    } else if change.settled_terrain == Some(true) && !state.settled_terrain_available {
        Some(F::SettledTerrain)
    } else {
        None
    }
}

fn carry_counter<T>(
    new: &Arc<Mutex<T>>,
    old: &Arc<Mutex<T>>,
    counter: impl Fn(&mut T) -> &mut u64,
) {
    if !Arc::ptr_eq(new, old) {
        // The old facade was still callable until publication. Read its final high-water mark
        // now, and release its lock before taking the new table's lock.
        let last = *counter(&mut old.lock().unwrap_or_else(|e| e.into_inner()));
        *counter(&mut new.lock().unwrap_or_else(|e| e.into_inner())) = last;
    }
}

/// Renderer methods that forward to its [`ModGpuResources`].
macro_rules! forward {
    ($($vis:vis fn $name:ident(&self $(, $arg:ident: $ty:ty)*) $(-> $ret:ty)?;)*) => {
        impl super::Renderer {
            $(
                $vis fn $name(&self $(, $arg: $ty)*) $(-> $ret)? {
                    self.mod_gpu.$name($($arg),*)
                }
            )*
        }
    };
}

forward! {
    pub fn create_mesh(&self, owner: Option<&'static str>, desc: &MeshDescriptor<'_>) -> Result<MeshRef, MeshError>;
    pub fn mesh_write_vertices(&self, owner: Option<&'static str>, mesh: MeshRef, binding: u8, byte_offset: u64, data: &[u8]) -> Result<(), MeshError>;
    pub fn mesh_write_indices(&self, owner: Option<&'static str>, mesh: MeshRef, byte_offset: u64, data: &[u8]) -> Result<(), MeshError>;
    pub fn mesh_replace(&self, owner: Option<&'static str>, mesh: MeshRef, desc: &MeshDescriptor<'_>) -> Result<(), MeshError>;
    pub fn mesh_release(&self, owner: Option<&'static str>, mesh: MeshRef) -> Result<(), MeshError>;
    pub fn clear_mod_meshes(&self);
    pub fn retire_disabled_mod_meshes(&self, disabled: &BTreeSet<String>);
    pub fn resolve_mod_mesh_indirect(&self, owner: Option<&'static str>, mesh: MeshRef, bindings: &[(u8, VertexFormat)]) -> Result<ResolvedMeshDraw, PipelineDrawError>;
    pub fn resolve_mod_mesh_draw(&self, owner: Option<&'static str>, mesh: MeshRef, bindings: &[(u8, VertexFormat)], topology: PrimitiveTopology, draw: &MeshDraw) -> Result<ResolvedMeshDraw, PipelineDrawError>;

    pub fn create_uniform_buffer(&self, owner: Option<&'static str>, bytes: &[u8]) -> Result<UniformBufferRef, BufferError>;
    pub fn uniform_buffer_write(&self, owner: Option<&'static str>, buffer: UniformBufferRef, byte_offset: u32, bytes: &[u8]) -> Result<(), BufferError>;
    pub fn uniform_buffer_release(&self, owner: Option<&'static str>, buffer: UniformBufferRef) -> Result<(), BufferError>;
    pub fn clear_mod_uniforms(&self);
    pub fn retire_disabled_mod_uniforms(&self, disabled: &BTreeSet<String>);
    pub fn resolve_mod_uniform_buffer(&self, owner: Option<&'static str>, handle: UniformBufferRef, min_size: u32) -> Result<(u64, wgpu::Buffer, u64), PipelineDrawError>;
    pub fn resolve_mod_standalone_texture(&self, id: &Identifier, read_png: impl FnOnce() -> Option<Vec<u8>>) -> Result<(u64, wgpu::TextureView), PipelineDrawError>;

    pub fn create_storage_buffer(&self, owner: Option<&'static str>, desc: &StorageBufferDescriptor) -> Result<StorageBufferRef, BufferError>;
    pub fn storage_buffer_write_range(&self, owner: Option<&'static str>, buffer: StorageBufferRef, offset: u64, data: &[u8]) -> Result<(), BufferError>;
    pub fn storage_buffer_size(&self, owner: Option<&'static str>, buffer: StorageBufferRef) -> Result<u64, BufferError>;
    pub fn storage_buffer_release(&self, owner: Option<&'static str>, buffer: StorageBufferRef) -> Result<(), BufferError>;
    pub fn retire_unloaded_mod_storage(&self, unloaded: &BTreeSet<String>);
    pub fn retire_unloaded_mod_readbacks(&self, unloaded: &BTreeSet<String>);
    pub fn storage_buffer_request_readback(&self, owner: Option<&'static str>, buffer: StorageBufferRef, offset: u64, len: u64) -> Result<ReadbackTicket, BufferError>;
    pub fn readback_poll(&self, owner: Option<&'static str>, ticket: ReadbackTicket) -> Result<Option<Vec<u8>>, BufferError>;
    pub fn readback_release(&self, owner: Option<&'static str>, ticket: ReadbackTicket) -> Result<(), BufferError>;
    pub fn resolve_mod_storage_range(&self, owner: Option<&'static str>, slice: StorageBufferSlice, min_size: u32) -> Result<ResolvedStorageRange, BufferError>;
    pub fn resolve_mod_storage_buffer(&self, owner: Option<&'static str>, handle: StorageBufferRef) -> Result<wgpu::Buffer, BufferError>;
    pub(super) fn flush_mod_storage(&self);
    pub(super) fn take_released_mod_storage(&self) -> Vec<u64>;

    pub fn render_capabilities(&self) -> RenderCapabilities;
    pub fn max_texture_dimension_2d(&self) -> u32;
    pub fn max_compute_workgroups_per_dimension(&self) -> u32;
    pub fn warn_frame_graph_cycle_once(&self, passes: &[String]);
    pub fn create_render_target(&self, owner: Option<&'static str>, desc: &RenderTargetDescriptor) -> Result<RenderTargetRef, RenderTargetError>;
    pub fn render_target_resize(&self, owner: Option<&'static str>, target: RenderTargetRef, size: [u32; 2]) -> Result<(), RenderTargetError>;
    pub fn render_target_size(&self, owner: Option<&'static str>, target: RenderTargetRef) -> Result<[u32; 2], RenderTargetError>;
    pub fn render_target_release(&self, owner: Option<&'static str>, target: RenderTargetRef) -> Result<(), RenderTargetError>;
    pub fn retire_unloaded_mod_render_targets(&self, unloaded: &BTreeSet<String>);
    pub fn resolve_mod_render_target_color(&self, owner: Option<&'static str>, target: RenderTargetRef, attachment: u8) -> Result<(u64, wgpu::TextureView, TargetMips), PipelineDrawError>;
    pub fn resolve_mod_render_target_color_mips(&self, owner: Option<&'static str>, view: mod_api::RenderTargetMipView) -> Result<(u64, wgpu::TextureView, TargetMips), PipelineDrawError>;
    pub fn resolve_mod_storage_image(&self, owner: Option<&'static str>, access: StorageImageAccess, image: StorageImageBinding) -> Result<(u64, wgpu::TextureView, wgpu::TextureFormat, TargetMips), PipelineDrawError>;
    pub fn resolve_mod_render_target_depth(&self, owner: Option<&'static str>, target: RenderTargetRef) -> Result<(u64, wgpu::TextureView), PipelineDrawError>;
    pub fn check_mod_render_target_level(&self, owner: Option<&'static str>, target: RenderTargetRef, mip_level: u32) -> Result<(), RenderTargetError>;
    pub fn resolve_mod_render_target(&self, owner: Option<&'static str>, target: RenderTargetRef, mip_level: u32) -> Result<ResolvedOffscreenTarget, RenderTargetError>;
    pub(super) fn take_released_mod_render_targets(&self) -> Vec<u64>;
}

impl super::Renderer {
    /// Points the depth attachment at `depth`, publishes the same view to the mod handles under
    /// a fresh binding ID, and returns the depth it retired.
    pub(super) fn swap_world_depth(&mut self, depth: wgpu::TextureView) -> wgpu::TextureView {
        self.mod_gpu.replace_world_depth(depth.clone());
        std::mem::replace(&mut self.depth, depth)
    }

    /// Points the mod handles at the views this renderer draws with now.
    pub(super) fn refresh_mod_frame_views(&self) {
        self.mod_gpu.set_frame_views(ModFrameState {
            entity_atlas: self.entity_atlas.clone(),
            lightmap: self.lightmap_view.clone(),
            entity_quad_capacity: self.entity_quad_capacity(),
            pack_iris: self.shader_pack_kind() == Some("iris"),
        });
    }

    /// The shareable handle on this renderer's device and mod tables.
    pub fn mod_gpu(&self) -> &ModGpuResources {
        &self.mod_gpu
    }
}
