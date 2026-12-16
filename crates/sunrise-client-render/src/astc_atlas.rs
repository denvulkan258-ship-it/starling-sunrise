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

/// Encodes RGBA8 pixels as valid ASTC 4x4 blocks using constant-color void-extent blocks
/// (`0xFC 0xFD 0xFF...` + RGBA UNORM16). Every 4x4 tile becomes its average colour; this is a
/// valid, standards-compliant ASTC stream with no external encoder dependency.
pub fn encode_astc_4x4_rgba8(pixels: &[u8], width: u32, height: u32) -> Option<Vec<u8>> {
    if !is_astc_4x4_aligned(width, height, 4) {
        return None;
    }
    let (w, h) = (width as usize, height as usize);
    if pixels.len() < w.checked_mul(h)?.checked_mul(4)? {
        return None;
    }
    let blocks_x = width / 4;
    let blocks_y = height / 4;
    let mut out = Vec::with_capacity(blocks_x as usize * blocks_y as usize * 16);
    for by in 0..blocks_y {
        for bx in 0..blocks_x {
            let mut sum = [0u32; 4];
            for dy in 0..4 {
                for dx in 0..4 {
                    let x = (bx * 4 + dx) as usize;
                    let y = (by * 4 + dy) as usize;
                    let i = (y * w + x) * 4;
                    for c in 0..4 {
                        sum[c] += u32::from(pixels[i + c]);
                    }
                }
            }
            out.extend_from_slice(&[0xFC, 0xFD, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF]);
            for c in 0..4 {
                let avg = ((sum[c] + 8) / 16) as u16;
                let unorm16 = avg * 257;
                out.extend_from_slice(&unorm16.to_le_bytes());
            }
        }
    }
    Some(out)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn astc_void_extent_blocks_are_16_bytes_per_4x4_tile() {
        let pixels = vec![255u8; 8 * 8 * 4];
        let blocks = encode_astc_4x4_rgba8(&pixels, 8, 8).unwrap();
        assert_eq!(blocks.len(), 4 * 16);
        assert_eq!(
            &blocks[..8],
            &[0xFC, 0xFD, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF]
        );
        assert_eq!(
            &blocks[8..16],
            &[0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF]
        );
        assert!(encode_astc_4x4_rgba8(&pixels, 7, 8).is_none());
        // The toggle is the caller's (opt-in through `SUNRISE_ASTC_ATLAS`), so the alignment
        // rule is what this test pins.
        assert!(is_astc_4x4_aligned(8, 8, 8));
        assert!(!is_astc_4x4_aligned(7, 8, 8));
    }
}
