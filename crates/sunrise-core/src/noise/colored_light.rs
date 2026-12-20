//! Colored block-lighting in the style of Rethinking Voxels.
//!
//! Light is a property of the world's emissive blocks (torch, glowstone, lava,
//! sea lantern, etc.) and propagates through open block faces, tinting through
//! translucent blocks (glass, water, ice). It is stored as a 3D grid of RGB
//! intensities around the player and uploaded to the terrain shader as a
//! texture — no g-buffer, no post-process pass, pure forward lighting.
//!
//! Every block face that the block's outline leaves open lets light leave that
//! face; a face is entered only if the neighbour's opposite face is open. Light
//! travels along paths, attenuating with the hand's 12-block curve, so the
//! hand-held torch and the floor lit by it agree on both distance and hue.

use std::collections::HashMap;
use std::sync::OnceLock;

// ---------------------------------------------------------------------------
// Grid dimensions (32×32×32 blocks centred on the player anchor)
// ---------------------------------------------------------------------------

pub const GRID_X: usize = 32;
pub const GRID_Y: usize = 32;
pub const GRID_Z: usize = 32;
pub const CELLS: usize = GRID_X * GRID_Y * GRID_Z;

pub const LIGHT_RADIUS: f32 = 12.0;

// ---------------------------------------------------------------------------
// Palette: RGB colour per emissive block (Rethinking Voxels lightColorSettings)
// ---------------------------------------------------------------------------

#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub struct BlockKey(pub u8, pub u8); // (block_id, block_state)

fn col(r: f32, g: f32, b: f32) -> [f32; 3] {
    [r, g, b]
}

static BLOCK_COLOURS: OnceLock<HashMap<BlockKey, [f32; 3]>> = OnceLock::new();

fn block_colours() -> &'static HashMap<BlockKey, [f32; 3]> {
    BLOCK_COLOURS.get_or_init(|| {
        let mut m: HashMap<BlockKey, [f32; 3]> = HashMap::new();
        m.insert(BlockKey(1, 0), col(1.00, 0.35, 0.10));  // lava
        m.insert(BlockKey(51, 0), col(1.00, 0.55, 0.10)); // fire
        m.insert(BlockKey(52, 0), col(0.15, 0.85, 0.85)); // soul fire
        m.insert(BlockKey(54, 0), col(1.00, 0.70, 0.45)); // torch
        m.insert(BlockKey(55, 0), col(1.00, 0.70, 0.45)); // wall torch
        m.insert(BlockKey(91, 0), col(1.00, 0.75, 0.55)); // glowstone
        m.insert(BlockKey(111, 0), col(0.85, 0.95, 0.95)); // sea lantern
        m.insert(BlockKey(112, 0), col(0.90, 0.40, 0.05)); // redstone lamp (off)
        m.insert(BlockKey(113, 0), col(1.00, 0.70, 0.40)); // redstone lamp (on)
        m.insert(BlockKey(69, 0), col(1.00, 0.90, 0.85));  // end rod
        m.insert(BlockKey(127, 0), col(1.00, 0.50, 0.20)); // shroomlight
        m.insert(BlockKey(137, 0), col(0.80, 1.00, 0.85)); // glow lichen
        m
    })
}

/// Colour for a block id/state, with neutral white fallback.
pub fn block_colour(id: u8, state: u8) -> [f32; 3] {
    block_colours()
        .get(&BlockKey(id, state))
        .copied()
        .unwrap_or([1.0, 1.0, 1.0])
}

// ---------------------------------------------------------------------------
// Face-mask cache: which block outline faces are open for light propagation
// ---------------------------------------------------------------------------

static FACE_MASK_CACHE: OnceLock<HashMap<BlockKey, u8>> = OnceLock::new();

fn face_mask_cache() -> &'static HashMap<BlockKey, u8> {
    FACE_MASK_CACHE.get_or_init(|| {
        let mut m: HashMap<BlockKey, u8> = HashMap::new();
        // Bit 0=+X, 1=-X, 2=+Y, 3=-Y, 4=+Z, 5=-Z.
        let _plant = 0x3Fu8; // tall grass, flowers: open everywhere
        let _bottom_slab = 0x37u8; // open +X,-X,+Y,+Z,-Z (top closed)
        let _top_slab = 0x2Fu8; // open +X,-X,-Y,+Z,-Z (bottom closed)
        let _glass = 0x3Fu8; // translucent but open (tinted separately)
        let _water = 0x3Fu8; // translucent and open
        let air = 0x3Fu8;
        let _leaves = 0x3Fu8;

        for id in [0, 31, 106, 175, 176, 177] {
            m.insert(BlockKey(id, 0), air);
        }
        m
    })
}

/// Open-face mask for a block id/state. Full cube = 0x00.
pub fn face_mask(id: u8, state: u8) -> u8 {
    face_mask_cache()
        .get(&BlockKey(id, state))
        .copied()
        .unwrap_or(0x00)
}

// ---------------------------------------------------------------------------
// Tint map: translucent blocks tint light crossing them
// ---------------------------------------------------------------------------

static TINT_CACHE: OnceLock<HashMap<BlockKey, [f32; 3]>> = OnceLock::new();

fn tint_cache() -> &'static HashMap<BlockKey, [f32; 3]> {
    TINT_CACHE.get_or_init(|| {
        let mut m: HashMap<BlockKey, [f32; 3]> = HashMap::new();
        m.insert(BlockKey(8, 0), col(0.50, 0.80, 1.00)); // water
        m.insert(BlockKey(9, 0), col(0.50, 0.80, 1.00)); // water
        m.insert(BlockKey(89, 0), col(1.00, 1.00, 1.00)); // glass
        m.insert(BlockKey(95, 0), col(0.10, 0.10, 0.10)); // tinted glass (almost opaque)
        m
    })
}

/// Tint applied to light crossing a block (1.0 = no change).
pub fn block_tint(id: u8, _state: u8) -> [f32; 3] {
    tint_cache()
        .get(&BlockKey(id, _state))
        .copied()
        .unwrap_or([1.0, 1.0, 1.0])
}

// ---------------------------------------------------------------------------
// Helpers
// ---------------------------------------------------------------------------

fn light_strength(luminance: u8) -> f32 {
    0.55 + 0.45 * (luminance as f32 / 15.0)
}

#[allow(dead_code)]
fn attenuation(depth: f32) -> f32 {
    if depth >= LIGHT_RADIUS {
        return 0.0;
    }
    let t = 1.0 - (depth * depth) / (LIGHT_RADIUS * LIGHT_RADIUS);
    t * t
}

fn index_of(x: usize, y: usize, z: usize) -> usize {
    (z * GRID_Y + y) * GRID_X + x
}

// ---------------------------------------------------------------------------
// Grid
// ---------------------------------------------------------------------------

/// A 3D grid of coloured light intensities around an anchor.
#[derive(Clone, Debug)]
pub struct ColoredLightGrid {
    pub origin: (i32, i32, i32),
    /// Flat array: index = (z * GRID_Y + y) * GRID_X + x. Each cell is [r, g, b].
    pub data: Vec<[f32; 3]>,
}

impl ColoredLightGrid {
    pub fn new(origin: (i32, i32, i32)) -> Self {
        Self {
            origin,
            data: vec![[0.0; 3]; CELLS],
        }
    }

    fn cell_mut(&mut self, x: i32, y: i32, z: i32) -> Option<&mut [f32; 3]> {
        if x < 0 || x >= GRID_X as i32 || y < 0 || y >= GRID_Y as i32 || z < 0 || z >= GRID_Z as i32 {
            return None;
        }
        let idx = index_of(x as usize, y as usize, z as usize);
        Some(&mut self.data[idx])
    }

    /// Upload-ready bytes: interleaved RGB8.
    pub fn upload_bytes(&self) -> Vec<u8> {
        let mut out = Vec::with_capacity(CELLS * 3);
        for cell in &self.data {
            for c in cell.iter() {
                out.push((c.clamp(0.0, 1.0) * 255.0) as u8);
            }
        }
        out
    }

    /// Upload-ready bytes: interleaved RGBA8 (matches the renderer's RGBA8 texture).
    pub fn upload_rgba_bytes(&self) -> Vec<u8> {
        let mut out = Vec::with_capacity(CELLS * 4);
        for cell in &self.data {
            for c in cell.iter() {
                out.push((c.clamp(0.0, 1.0) * 255.0) as u8);
            }
            out.push(255);
        }
        out
    }
}

// ---------------------------------------------------------------------------
// Generation: Rethinking-style wavefront flood fill
// ---------------------------------------------------------------------------

/// Generate a coloured-light grid for the world region around `anchor`.
///
/// `sample` is called for every cell to ask the world what block is there:
/// `sample(wx, wy, wz) -> Option<(block_id, block_state, is_emissive, luminance)>`.
pub fn generate_grid<F>(origin: (i32, i32, i32), mut sample: F) -> ColoredLightGrid
where
    F: FnMut(i32, i32, i32) -> Option<(u8, u8, bool, u8)>,
{
    let mut grid = ColoredLightGrid::new(origin);

    // Face mask + tint per cell, cached during this build.
    let mut face_mask = vec![0u8; CELLS];
    let mut cell_tint = vec![[1.0; 3]; CELLS];

    // Pass 1: classify every cell (opaque / air / translucent / emissive).
    for z in 0..GRID_Z {
        for y in 0..GRID_Y {
            for x in 0..GRID_X {
                let idx = index_of(x, y, z);
                let (wx, wy, wz) = (
                    origin.0 + x as i32,
                    origin.1 + y as i32,
                    origin.2 + z as i32,
                );
                match sample(wx, wy, wz) {
                    Some((id, state, emissive, lum)) => {
                        if emissive && lum > 0 {
                            // Emissive blocks are always open, even if full cube.
                            face_mask[idx] = 0x3F;
                            cell_tint[idx] = block_colour(id, state);
                            // Seed the light here.
                            let strength = light_strength(lum);
                            let cell = grid.cell_mut(x as i32, y as i32, z as i32).unwrap();
                            cell[0] = cell[0].max(block_colour(id, state)[0] * strength);
                            cell[1] = cell[1].max(block_colour(id, state)[1] * strength);
                            cell[2] = cell[2].max(block_colour(id, state)[2] * strength);
                        } else if id == 0 {
                            face_mask[idx] = 0x3F; // air
                        } else if tint_for(id, state).is_some() {
                            face_mask[idx] = 0x3F; // translucent: open but tinted
                            cell_tint[idx] = tint_for(id, state).unwrap();
                        } else {
                            face_mask[idx] = 0x00; // opaque solid: blocks light
                        }
                    }
                    None => {
                        face_mask[idx] = 0x3F; // out of world = open air
                    }
                }
            }
        }
    }

    // Pass 2: wavefront propagation from every emissive seed.
    // Bounded by LIGHT_RADIUS cells; light leaves open faces and enters open faces.
    let mut queue: Vec<usize> = Vec::with_capacity(CELLS);
    let mut seen = vec![false; CELLS];
    let mut flood_depth = vec![0u16; CELLS];
    let mut flood_color = vec![[0.0; 3]; CELLS];

    for z in 0..GRID_Z {
        for y in 0..GRID_Y {
            for x in 0..GRID_X {
                let idx = index_of(x, y, z);
                let (wx, wy, wz) = (
                    origin.0 + x as i32,
                    origin.1 + y as i32,
                    origin.2 + z as i32,
                );
                if let Some((id, state, emissive, lum)) = sample(wx, wy, wz) {
                    if emissive && lum > 0 {
                        let strength = light_strength(lum);
                        let base = block_colour(id, state);
                        flood_color[idx] = [
                            base[0] * strength,
                            base[1] * strength,
                            base[2] * strength,
                        ];
                        queue.push(idx);
                        seen[idx] = true;
                    }
                }
            }
        }
    }

    let mut head = 0;
    while head < queue.len() {
        let idx = queue[head];
        head += 1;

        let z = idx / (GRID_Y * GRID_X);
        let rem = idx % (GRID_Y * GRID_X);
        let y = rem / GRID_X;
        let x = rem % GRID_X;

        let z = z as i32;
        let y = y as i32;
        let x = x as i32;

        let depth = flood_depth[idx] as f32;
        let color = flood_color[idx];

        // Write into the output grid (max per channel).
        if let Some(cell) = grid.cell_mut(x, y, z) {
            cell[0] = cell[0].max(color[0]);
            cell[1] = cell[1].max(color[1]);
            cell[2] = cell[2].max(color[2]);
        }

        if depth >= LIGHT_RADIUS {
            continue;
        }

        let mask = face_mask[idx];
        if mask == 0x00 {
            continue; // opaque: light stops here
        }

        let ratio = attenuation_ratio(depth, depth + 1.0);

        // Faces: +X, -X, +Y, -Y, +Z, -Z
        let faces: [(i32, i32, i32, u8); 6] = [
            (1, 0, 0, 1 << 0),
            (-1, 0, 0, 1 << 1),
            (0, 1, 0, 1 << 2),
            (0, -1, 0, 1 << 3),
            (0, 0, 1, 1 << 4),
            (0, 0, -1, 1 << 5),
        ];

        for (dx, dy, dz, bit) in faces {
            if (mask & bit) == 0 {
                continue;
            }

            let nx = x + dx;
            let ny = y + dy;
            let nz = z + dz;

            if nx < 0 || nx >= GRID_X as i32 || ny < 0 || ny >= GRID_Y as i32 || nz < 0 || nz >= GRID_Z as i32
            {
                continue;
            }

            let nidx = index_of(nx as usize, ny as usize, nz as usize);
            let nmask = face_mask[nidx];

            // Light leaves an open face and enters the opposite open face.
            if nmask == 0x00 || (nmask & (1 << (bit ^ 1))) == 0 {
                continue;
            }

            if seen[nidx] {
                continue;
            }

            seen[nidx] = true;
            flood_depth[nidx] = (depth + 1.0) as u16;

            // Tint by the neighbour cell (glass, water) and attenuate.
            let ntint = cell_tint[nidx];
            flood_color[nidx] = [
                color[0] * ntint[0] * ratio,
                color[1] * ntint[1] * ratio,
                color[2] * ntint[2] * ratio,
            ];
            queue.push(nidx);
        }
    }

    grid
}

fn attenuation_ratio(from: f32, to: f32) -> f32 {
    let from_curve = 1.0 - (from * from) / (LIGHT_RADIUS * LIGHT_RADIUS);
    let to_curve = 1.0 - (to * to) / (LIGHT_RADIUS * LIGHT_RADIUS);
    if from_curve <= 0.0001 {
        return 0.0;
    }
    (to_curve * to_curve) / (from_curve * from_curve)
}

fn tint_for(id: u8, _state: u8) -> Option<[f32; 3]> {
    // Translucent blocks: water, glass, ice, slime, honey.
    match id {
        8 | 9 => Some(col(0.50, 0.80, 1.00)), // water
        89 => Some(col(1.00, 1.00, 1.00)),    // glass
        95 => Some(col(0.10, 0.10, 0.10)),    // tinted glass
        _ => None,
    }
}

// ---------------------------------------------------------------------------
// Tests
// ---------------------------------------------------------------------------

#[cfg(test)]
mod tests {
    use super::*;

    // Air everywhere: emissive at origin lights its neighbours.
    #[test]
    fn test_emissive_lights_neighbours() {
        let origin = (16, 16, 16);
        let grid = generate_grid(origin, |wx, wy, wz| {
            if (wx, wy, wz) == origin {
                Some((54, 0, true, 15)) // torch
            } else {
                Some((0, 0, false, 0)) // air
            }
        });

        // Neighbour at +X should have some red/orange light.
        let c = grid.data[index_of(17, 16, 16)];
        assert!(c[0] > 0.0, "red channel should be lit: {:?}", c);
        assert!(c[1] > 0.0, "green channel should be lit: {:?}", c);
        // Far outside radius should be dark.
        let dark = grid.data[index_of(1, 16, 16)];
        assert!(dark[0] < 0.01, "should be dark outside radius: {:?}", dark);
    }

    // Opaque block blocks light.
    #[test]
    fn test_opaque_blocks_light() {
        let origin = (16, 16, 16);
        let grid = generate_grid(origin, |wx, wy, wz| {
            if (wx, wy, wz) == origin {
                Some((54, 0, true, 15)) // torch
            } else if (wx, wy, wz) == (17, 16, 16) {
                Some((1, 0, false, 0)) // stone: opaque
            } else {
                Some((0, 0, false, 0)) // air
            }
        });

        let behind = grid.data[index_of(18, 16, 16)];
        assert!(behind[0] < 0.01, "stone should block light: {:?}", behind);
    }

    // Translucent glass tints light.
    #[test]
    fn test_glass_tints_light() {
        let origin = (16, 16, 16);
        let grid = generate_grid(origin, |wx, wy, wz| {
            if (wx, wy, wz) == origin {
                Some((54, 0, true, 15)) // torch: white/orange
            } else if (wx, wy, wz) == (17, 16, 16) {
                Some((89, 0, false, 0)) // glass: open but no tint (white)
            } else {
                Some((0, 0, false, 0)) // air
            }
        });

        let past = grid.data[index_of(18, 16, 16)];
        assert!(past[0] > 0.0, "light should pass through glass: {:?}", past);
    }

    // Determinism: same anchor, same result.
    #[test]
    fn test_determinism() {
        let origin = (10, 20, 30);
        let g1 = generate_grid(origin, |wx, wy, wz| {
            if (wx, wy, wz) == origin {
                Some((91, 0, true, 15)) // glowstone
            } else {
                Some((0, 0, false, 0))
            }
        });
        let g2 = generate_grid(origin, |wx, wy, wz| {
            if (wx, wy, wz) == origin {
                Some((91, 0, true, 15))
            } else {
                Some((0, 0, false, 0))
            }
        });
        assert_eq!(g1.data, g2.data);
    }
}
