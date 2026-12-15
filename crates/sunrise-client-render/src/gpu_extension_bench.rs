//! Detecção de extensões de GPU na inicialização e micro-benchmark comparando
//! o caminho com extensão vs. o caminho padrão, ativando a extensão apenas quando
//! houver ganho real de performance.

use std::time::{Duration, Instant};

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct GpuExtensions {
    pub color_buffer_half_float: bool,
    pub framebuffer_fetch: bool,
    pub pixel_local_storage: bool,
    pub gpu_shader5: bool,
    pub texture_3d: bool,
}

impl GpuExtensions {
    /// Detecta extensões suportadas a partir da lista de extensões GL/Vulkan.
    pub fn from_extension_list<'a>(exts: impl IntoIterator<Item = &'a str>) -> Self {
        let mut out = Self::default();
        for ext in exts {
            match ext.trim() {
                "GL_EXT_color_buffer_half_float" | "GL_EXT_color_buffer_float" => {
                    out.color_buffer_half_float = true;
                }
                "GL_ARM_shader_framebuffer_fetch" => out.framebuffer_fetch = true,
                "GL_EXT_shader_pixel_local_storage" => out.pixel_local_storage = true,
                "GL_EXT_gpu_shader5" | "GL_OES_gpu_shader5" => out.gpu_shader5 = true,
                "GL_OES_texture_3D" => out.texture_3d = true,
                _ => {}
            }
        }
        out
    }
}

#[derive(Clone, Copy, Debug)]
pub struct ExtensionBenchResult {
    pub standard_time: Duration,
    pub extension_time: Duration,
    pub use_extension: bool,
    pub speedup_ratio: f32,
}

/// Executa um micro-benchmark na inicialização comparando o método padrão
/// contra o método com extensão (quando disponível) e escolhe o mais rápido.
pub fn benchmark_extension_vs_standard<FStd, FExt>(
    extension_available: bool,
    iterations: u32,
    mut run_standard: FStd,
    mut run_extension: FExt,
) -> ExtensionBenchResult
where
    FStd: FnMut(),
    FExt: FnMut(),
{
    let iters = iterations.max(1);

    let t0 = Instant::now();
    for _ in 0..iters {
        run_standard();
    }
    let standard_time = t0.elapsed();

    if !extension_available {
        return ExtensionBenchResult {
            standard_time,
            extension_time: Duration::ZERO,
            use_extension: false,
            speedup_ratio: 1.0,
        };
    }

    let t1 = Instant::now();
    for _ in 0..iters {
        run_extension();
    }
    let extension_time = t1.elapsed();

    let std_ns = standard_time.as_nanos().max(1) as f32;
    let ext_ns = extension_time.as_nanos().max(1) as f32;
    let speedup_ratio = std_ns / ext_ns;
    // Só ativa a extensão se houver ganho mensurável (> 5%).
    let use_extension = speedup_ratio > 1.05;

    ExtensionBenchResult {
        standard_time,
        extension_time,
        use_extension,
        speedup_ratio,
    }
}
