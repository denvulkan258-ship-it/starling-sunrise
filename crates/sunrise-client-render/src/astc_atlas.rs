//! Suporte opcional a compressão de atlas em ASTC 4x4 (1 byte/pixel vs 4 bytes/pixel RGBA8),
//! com validação estrita de alinhamento 4x4 para evitar qualquer sangramento de UV ou troca de faces.

use crate::shader_feature_toggles::ShaderFeatureToggles;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum AstcBlockSize {
    Astc4x4,
}

/// Garante que o atlas e os tiles (ex.: 16x16) estejam alinhados em blocos 4x4
/// para que não haja sangramento de borda nem erro de UV entre faces.
#[inline]
pub const fn is_astc_4x4_aligned(width: u32, height: u32, tile_size: u32) -> bool {
    width > 0
        && height > 0
        && (width % 4 == 0)
        && (height % 4 == 0)
        && (tile_size == 0 || (tile_size % 4 == 0))
}

/// Retorna `true` apenas se o toggle `astc_atlas_compression` estiver ativo,
/// a GPU suportar ASTC e as dimensões do atlas forem múltiplas de 4.
pub fn should_use_astc(gpu_supports_astc: bool, width: u32, height: u32, tile_size: u32) -> bool {
    gpu_supports_astc
        && ShaderFeatureToggles::current().astc_atlas_compression
        && is_astc_4x4_aligned(width, height, tile_size)
}
