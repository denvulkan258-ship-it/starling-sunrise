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
    fs::read(cache_path(cache_dir, backend)).ok().filter(|b| !b.is_empty())
}

/// Salva o cache binário em disco se `binary_shader_cache` estiver ativo.
pub fn save_pipeline_cache(cache_dir: &Path, backend: GpuBackendKind, bytes: &[u8]) -> std::io::Result<()> {
    if !ShaderFeatureToggles::current().binary_shader_cache || bytes.is_empty() {
        return Ok(());
    }
    fs::create_dir_all(cache_dir)?;
    fs::write(cache_path(cache_dir, backend), bytes)
}
