//! Toggles em runtime para ativar/desativar cada efeito gráfico sem recompilar o APK,
//! pré-configurados com os vencedores dos benchmarks na Mali-G52 MC2 e integrados
//! ao micro-benchmark de extensões de GPU na inicialização.

use crate::gpu_extension_bench::{GpuExtensions, benchmark_extension_vs_standard};
use std::sync::OnceLock;
use std::sync::atomic::{AtomicBool, Ordering};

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
pub static GPU_EXTENSION_AUTOBENCH: AtomicBool = AtomicBool::new(true);
pub static USE_GPU_EXTENSION_PATH: AtomicBool = AtomicBool::new(false);
pub static ASTC_ATLAS_COMPRESSION: AtomicBool = AtomicBool::new(false);

fn env_bool(name: &str, default: bool) -> bool {
    match std::env::var(name) {
        Ok(v) => match v.trim().to_ascii_lowercase().as_str() {
            "1" | "true" | "yes" | "on" => true,
            "0" | "false" | "no" | "off" => false,
            _ => default,
        },
        Err(_) => default,
    }
}

static CONFIGURED: OnceLock<()> = OnceLock::new();

/// Reads the optional `SUNRISE_*` environment overrides once per process. The defaults
/// stay the values from the original fork; the renderer calls this before building shaders
/// and devices so every toggle below is live runtime configuration, not dead code.
pub fn configure_from_env() {
    CONFIGURED.get_or_init(|| {
        let current = ShaderFeatureToggles::current();
        COLORED_LIGHTING.store(
            env_bool("SUNRISE_COLORED_LIGHTING", current.colored_lighting),
            Ordering::Relaxed,
        );
        ALPHA255_EMISSION.store(
            env_bool("SUNRISE_ALPHA255_EMISSION", current.alpha255_emission),
            Ordering::Relaxed,
        );
        BITGRID_DYNAMIC_LIGHTS.store(
            env_bool(
                "SUNRISE_BITGRID_DYNAMIC_LIGHTS",
                current.bitgrid_dynamic_lights,
            ),
            Ordering::Relaxed,
        );
        DIRECTIONAL_SHADOW_DOT_AO.store(
            env_bool(
                "SUNRISE_DIRECTIONAL_SHADOW_DOT_AO",
                current.directional_shadow_dot_ao,
            ),
            Ordering::Relaxed,
        );
        WATER_FRESNEL_GERSTNER.store(
            env_bool(
                "SUNRISE_WATER_FRESNEL_GERSTNER",
                current.water_fresnel_gerstner,
            ),
            Ordering::Relaxed,
        );
        POST_ACES_KAWASE_SHARPEN_VIG.store(
            env_bool(
                "SUNRISE_POST_ACES_KAWASE_SHARPEN_VIG",
                current.post_aces_kawase_sharpen_vig,
            ),
            Ordering::Relaxed,
        );
        SSAO_4TAP.store(
            env_bool("SUNRISE_SSAO_4TAP", current.ssao_4tap),
            Ordering::Relaxed,
        );
        ATMOSPHERE_FAST_RAYLEIGH_MIE.store(
            env_bool(
                "SUNRISE_ATMOSPHERE_FAST_RAYLEIGH_MIE",
                current.atmosphere_fast_rayleigh_mie,
            ),
            Ordering::Relaxed,
        );
        MATERIALS_FAST_PBR_SSS_RIM.store(
            env_bool(
                "SUNRISE_MATERIALS_FAST_PBR_SSS_RIM",
                current.materials_fast_pbr_sss_rim,
            ),
            Ordering::Relaxed,
        );
        BINARY_SHADER_CACHE.store(
            env_bool("SUNRISE_BINARY_SHADER_CACHE", current.binary_shader_cache),
            Ordering::Relaxed,
        );
        USE_GPU_EXTENSION_PATH.store(
            env_bool(
                "SUNRISE_GPU_EXTENSION_AUTOBENCH",
                current.gpu_extension_autobench,
            ),
            Ordering::Relaxed,
        );
        ASTC_ATLAS_COMPRESSION.store(
            env_bool("SUNRISE_ASTC_ATLAS", current.astc_atlas_compression),
            Ordering::Relaxed,
        );
    });
}

/// Whether the startup benchmark chose the extension path over the standard path.
pub fn gpu_extension_path_enabled() -> bool {
    USE_GPU_EXTENSION_PATH.load(Ordering::Relaxed)
}

/// Where the benchmark's decision for this GPU is kept, beside the pipeline cache: a start
/// after the first reads it back instead of measuring again.
fn bench_cache_file() -> std::path::PathBuf {
    crate::logging::private_home()
        .join("cache")
        .join("gpu-extension-bench.txt")
}

/// The decision `text` (a saved file) holds for `key`, if it is that GPU's.
fn parse_saved_bench(text: &str, key: &str) -> Option<bool> {
    let (saved_key, value) = text.trim_end().rsplit_once('\t')?;
    (saved_key == key).then(|| value == "1")
}

/// The decision an earlier start saved for `key`, if any.
fn saved_bench(key: &str) -> Option<bool> {
    parse_saved_bench(&std::fs::read_to_string(bench_cache_file()).ok()?, key)
}

fn save_bench(key: &str, use_extension: bool) {
    let path = bench_cache_file();
    if let Some(dir) = path.parent() {
        let _ = std::fs::create_dir_all(dir);
    }
    let _ = std::fs::write(path, format!("{key}\t{}\n", u8::from(use_extension)));
}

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
            gpu_extension_autobench: GPU_EXTENSION_AUTOBENCH.load(Ordering::Relaxed),
            astc_atlas_compression: ASTC_ATLAS_COMPRESSION.load(Ordering::Relaxed),
        }
    }

    /// Runs the detection + micro-benchmark at startup and enables the extension path only when
    /// it is measurably faster. `adapter_key` names the GPU (name, driver, backend): a start after
    /// the first reads the saved decision back and does not measure again.
    pub fn init_with_gpu_bench<FStd, FExt>(
        exts: GpuExtensions,
        adapter_key: &str,
        run_standard: FStd,
        run_extension: FExt,
    ) -> bool
    where
        FStd: FnMut(),
        FExt: FnMut(),
    {
        let adapter_key = adapter_key.replace('\t', " ");
        if let Some(saved) = saved_bench(&adapter_key) {
            USE_GPU_EXTENSION_PATH.store(saved, Ordering::Relaxed);
            return saved;
        }
        let has_ext = exts.framebuffer_fetch || exts.pixel_local_storage || exts.gpu_shader5;
        let res = benchmark_extension_vs_standard(has_ext, 16, run_standard, run_extension);
        USE_GPU_EXTENSION_PATH.store(res.use_extension, Ordering::Relaxed);
        save_bench(&adapter_key, res.use_extension);
        res.use_extension
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn a_saved_decision_is_read_back_only_for_its_own_gpu() {
        let text = "Mali-G52 r32p1 v1.2 Vulkan\t1\n";
        assert_eq!(
            parse_saved_bench(text, "Mali-G52 r32p1 v1.2 Vulkan"),
            Some(true)
        );
        assert_eq!(
            parse_saved_bench(text, "Adreno 740 v1.3 Vulkan"),
            None,
            "another GPU measures on its own"
        );
        assert_eq!(parse_saved_bench("", "x"), None);
        assert_eq!(
            parse_saved_bench(
                "Mali-G52 r32p1 v1.2 Vulkan\t0\n",
                "Mali-G52 r32p1 v1.2 Vulkan"
            ),
            Some(false)
        );
    }
}
