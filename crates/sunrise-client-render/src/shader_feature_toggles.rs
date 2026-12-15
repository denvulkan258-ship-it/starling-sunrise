//! Toggles em runtime para ativar/desativar cada efeito gráfico sem recompilar o APK,
//! pré-configurados com os vencedores dos benchmarks na Mali-G52 MC2 e integrados
//! ao micro-benchmark de extensões de GPU na inicialização.

use std::sync::atomic::{AtomicBool, Ordering};
use crate::gpu_extension_bench::{benchmark_extension_vs_standard, GpuExtensions};

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct ShaderFeatureToggles {
    pub colored_lighting: bool,
    pub alpha255_emission: bool,
    pub bitgrid_dynamic_lights: bool,
    pub directional_shadow_dot_ao: bool,
    pub water_fresnel_gerstner: bool,
    pub post_aces_kawase_sharpen_vig: bool,
    pub ssao_4tap: bool,
    pub atmosphere_fast_rayleigh_mie: bool,
    pub materials_fast_pbr_sss_rim: bool,
    pub binary_shader_cache: bool,
    pub gpu_extension_autobench: bool,
    pub astc_atlas_compression: bool,
}

impl Default for ShaderFeatureToggles {
    fn default() -> Self {
        Self {
            colored_lighting: true,
            alpha255_emission: true,
            bitgrid_dynamic_lights: true,
            directional_shadow_dot_ao: true,
            water_fresnel_gerstner: true,
            post_aces_kawase_sharpen_vig: true,
            ssao_4tap: true,
            atmosphere_fast_rayleigh_mie: true,
            materials_fast_pbr_sss_rim: true,
            binary_shader_cache: true,
            gpu_extension_autobench: true,
            astc_atlas_compression: false,
        }
    }
}

pub static COLORED_LIGHTING: AtomicBool = AtomicBool::new(true);
pub static ALPHA255_EMISSION: AtomicBool = AtomicBool::new(true);
pub static BITGRID_DYNAMIC_LIGHTS: AtomicBool = AtomicBool::new(true);
pub static DIRECTIONAL_SHADOW_DOT_AO: AtomicBool = AtomicBool::new(true);
pub static WATER_FRESNEL_GERSTNER: AtomicBool = AtomicBool::new(true);
pub static POST_ACES_KAWASE_SHARPEN_VIG: AtomicBool = AtomicBool::new(true);
pub static SSAO_4TAP: AtomicBool = AtomicBool::new(true);
pub static ATMOSPHERE_FAST_RAYLEIGH_MIE: AtomicBool = AtomicBool::new(true);
pub static MATERIALS_FAST_PBR_SSS_RIM: AtomicBool = AtomicBool::new(true);
pub static BINARY_SHADER_CACHE: AtomicBool = AtomicBool::new(true);
pub static USE_GPU_EXTENSION_PATH: AtomicBool = AtomicBool::new(false);
pub static ASTC_ATLAS_COMPRESSION: AtomicBool = AtomicBool::new(false);

impl ShaderFeatureToggles {
    /// Lê o estado atual dos toggles em runtime.
    pub fn current() -> Self {
        Self {
            colored_lighting: COLORED_LIGHTING.load(Ordering::Relaxed),
            alpha255_emission: ALPHA255_EMISSION.load(Ordering::Relaxed),
            bitgrid_dynamic_lights: BITGRID_DYNAMIC_LIGHTS.load(Ordering::Relaxed),
            directional_shadow_dot_ao: DIRECTIONAL_SHADOW_DOT_AO.load(Ordering::Relaxed),
            water_fresnel_gerstner: WATER_FRESNEL_GERSTNER.load(Ordering::Relaxed),
            post_aces_kawase_sharpen_vig: POST_ACES_KAWASE_SHARPEN_VIG.load(Ordering::Relaxed),
            ssao_4tap: SSAO_4TAP.load(Ordering::Relaxed),
            atmosphere_fast_rayleigh_mie: ATMOSPHERE_FAST_RAYLEIGH_MIE.load(Ordering::Relaxed),
            materials_fast_pbr_sss_rim: MATERIALS_FAST_PBR_SSS_RIM.load(Ordering::Relaxed),
            binary_shader_cache: BINARY_SHADER_CACHE.load(Ordering::Relaxed),
            gpu_extension_autobench: USE_GPU_EXTENSION_PATH.load(Ordering::Relaxed),
            astc_atlas_compression: ASTC_ATLAS_COMPRESSION.load(Ordering::Relaxed),
        }
    }

    /// Executa a detecção + micro-benchmark na inicialização e ativa o caminho
    /// por extensão apenas se for mensuravelmente mais rápido que o padrão.
    pub fn init_with_gpu_bench<FStd, FExt>(
        exts: GpuExtensions,
        run_standard: FStd,
        run_extension: FExt,
    ) -> bool
    where
        FStd: FnMut(),
        FExt: FnMut(),
    {
        let has_ext = exts.framebuffer_fetch || exts.pixel_local_storage || exts.gpu_shader5;
        let res = benchmark_extension_vs_standard(has_ext, 16, run_standard, run_extension);
        USE_GPU_EXTENSION_PATH.store(res.use_extension, Ordering::Relaxed);
        res.use_extension
    }
}
