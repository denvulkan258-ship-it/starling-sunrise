package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientRenderClientHost (23 methods).
 */
public interface ClientRenderClientHost {
    /** Side: client | Area: client_render | Rust: {@code fn item_uses_block_light(&self, stack: &ItemStack, context: ItemDisplayContext) -> bool;} */
    Object item_uses_block_light(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn prepare_item( &self, stack: &ItemStack, display: ItemDisplayContext, seed: i32, ) -> Result<PreparedItemRef, ModelError>;} */
    Object prepare_item(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn refresh_render_visibility(&mut self);} */
    Object refresh_render_visibility(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn set_section_dirty(&mut self, section: [i32; 3], with_neighbors: bool) -> bool;} */
    Object set_section_dirty(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn set_blocks_dirty(&mut self, min: [i32; 3], max: [i32; 3]);} */
    Object set_blocks_dirty(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn visit_rendered_chunk_columns( &self, visit: &mut dyn FnMut([i32; 2]) -> core::ops::ControlFlow<()>, ) -> core::ops::ControlFlow<()>;} */
    Object visit_rendered_chunk_columns(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn refresh_biome_colors(&mut self);} */
    Object refresh_biome_colors(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn create_dynamic_texture( &mut self, id: &Identifier, width: u32, height: u32, mip_levels: u32, rgba: &[u8], ) -> Result<(), DynamicTextureError>;} */
    Object create_dynamic_texture(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn update_dynamic_texture( &mut self, id: &Identifier, width: u32, height: u32, rgba: &[u8], ) -> Result<(), DynamicTextureError>;} */
    Object update_dynamic_texture(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn update_dynamic_texture_region( &mut self, id: &Identifier, mip_level: u32, origin: [u32; 2], size: [u32; 2], rgba: &[u8], ) -> Result<(), DynamicTextureError>;} */
    Object update_dynamic_texture_region(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn release_dynamic_texture(&mut self, id: &Identifier) -> Result<(), DynamicTextureError>;} */
    Object release_dynamic_texture(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn biome_tint(&self, pos: [i32; 3], resolver: ColorResolver) -> Result<u32, LevelReadError>;} */
    Object biome_tint(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn block_tint_color(&self, state: BlockState, tint_index: i32, pos: [i32; 3]) -> Option<u32>;} */
    Object block_tint_color(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn set_block_extra_models( &mut self, pos: [i32; 3], models: &[ModelRef], ) -> Result<(), BlockExtraModelsError>;} */
    Object set_block_extra_models(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn block_sprites(&self, blocks: &[BlockState]) -> Vec<Option<BlockSprites>>;} */
    Object block_sprites(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn texture_sprites(&self, textures: &[&str]) -> Vec<Option<SpriteRef>>;} */
    Object texture_sprites(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn gui_sprite(&self, sprite: &Identifier) -> Option<AtlasRegion>;} */
    Object gui_sprite(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn block_sprites_version(&self) -> u64;} */
    Object block_sprites_version(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn create_mesh(&self, desc: &MeshDescriptor<'_>) -> Result<MeshRef, MeshError>;} */
    Object create_mesh(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn create_uniform_buffer(&self, bytes: &[u8]) -> Result<UniformBufferRef, BufferError>;} */
    Object create_uniform_buffer(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn create_storage_buffer( &self, desc: &StorageBufferDescriptor, ) -> Result<StorageBufferRef, BufferError>;} */
    Object create_storage_buffer(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn create_render_target( &self, desc: &RenderTargetDescriptor, ) -> Result<RenderTargetRef, RenderTargetError>;} */
    Object create_render_target(Object... args);

    /** Side: client | Area: client_render | Rust: {@code fn render_capabilities(&self) -> RenderCapabilities;} */
    Object render_capabilities(Object... args);
}
