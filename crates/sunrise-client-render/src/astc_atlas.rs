//! Suporte opcional a compressão de atlas em ASTC 4x4 (1 byte/pixel vs 4 bytes/pixel RGBA8),
//! com validação estrita de alinhamento 4x4 para evitar qualquer sangramento de UV ou troca de faces.

use crate::shader_feature_toggles::ShaderFeatureToggles;
use std::path::Path;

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

/// A content key for the atlas bytes (FNV-1a 64): an unchanged atlas reads the same file back,
/// a changed one re-encodes.
fn content_key(pixels: &[u8]) -> u64 {
    let mut hash = 0xcbf2_9ce4_8422_2325u64;
    for &byte in pixels {
        hash ^= u64::from(byte);
        hash = hash.wrapping_mul(0x0000_0100_0000_01b3);
    }
    hash
}

/// The atlas encoded as ASTC 4x4, from `<home>/cache/hud-atlas-<w>x<h>-<key>.astc` when that file
/// holds a complete stream, else encoded now and kept there for the next start. A cache that
/// cannot be read or written costs nothing: the bytes still ship for this launch.
pub fn cached_astc_atlas(home: &Path, pixels: &[u8], width: u32, height: u32) -> Option<Vec<u8>> {
    if !is_astc_4x4_aligned(width, height, 4) {
        return None;
    }
    let expected = (width as usize / 4) * (height as usize / 4) * 16;
    let path = home.join("cache").join(format!(
        "hud-atlas-{width}x{height}-{:016x}.astc",
        content_key(pixels)
    ));
    if let Ok(bytes) = std::fs::read(&path) {
        if bytes.len() == expected {
            return Some(bytes);
        }
    }
    let bytes = encode_astc_4x4_rgba8(pixels, width, height)?;
    if let Some(dir) = path.parent() {
        let _ = std::fs::create_dir_all(dir);
    }
    let _ = std::fs::write(&path, &bytes);
    Some(bytes)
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

    #[test]
    fn the_atlas_is_encoded_once_and_read_back_from_the_cache() {
        let dir = std::env::temp_dir().join(format!(
            "sunrise-astc-{}-{}",
            std::process::id(),
            std::time::SystemTime::now()
                .duration_since(std::time::UNIX_EPOCH)
                .unwrap()
                .as_nanos()
        ));
        let pixels = vec![128u8; 8 * 8 * 4];
        let first = cached_astc_atlas(&dir, &pixels, 8, 8).unwrap();
        let second = cached_astc_atlas(&dir, &pixels, 8, 8).unwrap();
        assert_eq!(first, second, "the same atlas reads the same stream back");
        // A different atlas is a different file, not a stale read.
        let other = cached_astc_atlas(&dir, &[0u8; 8 * 8 * 4], 8, 8).unwrap();
        assert_ne!(first, other);
        assert_eq!(std::fs::read_dir(dir.join("cache")).unwrap().count(), 2);
        let _ = std::fs::remove_dir_all(&dir);
    }
}
