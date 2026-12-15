//! Cache persistente de shaders/pipelines em disco para Vulkan (VkPipelineCache)
//! e OpenGL ES (glProgramBinary), evitando recompilação a cada inicialização.

use std::fs;
use std::path::{Path, PathBuf};

use crate::shader_feature_toggles::ShaderFeatureToggles;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum GpuBackendKind {
    Vulkan,
    OpenGlEs,
}

impl GpuBackendKind {
    pub fn cache_filename(self) -> &'static str {
        match self {
            Self::Vulkan => "vulkan_pipeline_cache.bin",
            Self::OpenGlEs => "gles_program_cache.bin",
        }
    }
}

/// Retorna o caminho do arquivo de cache para o backend ativo.
pub fn cache_path(cache_dir: &Path, backend: GpuBackendKind) -> PathBuf {
    cache_dir.join(backend.cache_filename())
}

/// Carrega o cache binário do disco se `binary_shader_cache` estiver ativo.
pub fn load_pipeline_cache(cache_dir: &Path, backend: GpuBackendKind) -> Option<Vec<u8>> {
    if !ShaderFeatureToggles::current().binary_shader_cache {
        return None;
    }
    fs::read(cache_path(cache_dir, backend))
        .ok()
        .filter(|b| !b.is_empty())
}

/// Salva o cache binário em disco se `binary_shader_cache` estiver ativo.
pub fn save_pipeline_cache(
    cache_dir: &Path,
    backend: GpuBackendKind,
    bytes: &[u8],
) -> std::io::Result<()> {
    if !ShaderFeatureToggles::current().binary_shader_cache || bytes.is_empty() {
        return Ok(());
    }
    fs::create_dir_all(cache_dir)?;
    fs::write(cache_path(cache_dir, backend), bytes)
}

/// Configures the driver's binary pipeline cache for the active backend. On Vulkan Android
/// wgpu-hal seeds every VkPipelineCache from this path; the module's toggle decides whether
/// persistent binary caching is active at all.
pub fn configure_driver_cache(path: &Path) {
    if !ShaderFeatureToggles::current().binary_shader_cache {
        log::info!("Sunrise shader cache: binary pipeline cache disabled by toggle");
        return;
    }
    #[cfg(target_os = "android")]
    {
        log::info!(
            "Sunrise shader cache: Vulkan pipeline cache at {}",
            path.display()
        );
        wgpu::hal::vulkan::disk_cache::set_file(path.to_path_buf());
    }
    #[cfg(not(target_os = "android"))]
    let _ = path;
}

/// Saves the driver's compiled pipelines (Vulkan `VkPipelineCache`) to the configured file,
/// gated by `binary_shader_cache`. The write happens on wgpu-hal's background thread.
pub fn flush_driver_cache(backend: GpuBackendKind) {
    if !ShaderFeatureToggles::current().binary_shader_cache {
        return;
    }
    match backend {
        GpuBackendKind::Vulkan => {
            #[cfg(target_os = "android")]
            wgpu::hal::vulkan::disk_cache::save();
        }
        GpuBackendKind::OpenGlEs => {
            // wgpu's GLES backend has no program-binary disk cache hook; the GLES filename is
            // still used by load_pipeline_cache/save_pipeline_cache for custom Blob caches.
        }
    }
}
