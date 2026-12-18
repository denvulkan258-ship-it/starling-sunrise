//! World generation using OpenSimplex2 as the default noise algorithm.
//!
//! This module integrates OpenSimplex2 noise functions (fBm, Ridged Multifractal,
//! Hybrid Multifractal) into the Sunrise world generation pipeline, providing
//! realistic terrain with mountains, valleys, plains, biomes, and 3D caves.

use crate::noise::opensimplex2::{
    fbm_2d as os_fbm_2d, hybrid_multifractal_2d as os_hybrid_2d,
    noise_2d as os_noise_2d, noise_3d as os_noise_3d,
    ridged_multifractal_2d as os_ridged_2d,
};

// Block type IDs (compatible with vanilla Minecraft)
pub const AIR: u8 = 0;
pub const STONE: u8 = 1;
pub const DIRT: u8 = 2;
pub const GRASS: u8 = 3;
pub const OCEAN: u8 = 8;
pub const BEACH: u8 = 5;
pub const MOUNTAIN: u8 = 6;
pub const PLAINS: u8 = 3;
pub const DRY: u8 = 7;
pub const WET: u8 = 8;

// Chunk dimensions (compatible with vanilla)
pub const CHUNK_SIZE: usize = 16;
pub const WORLD_HEIGHT: usize = 128;
pub const COLUMN_COUNT: usize = CHUNK_SIZE * CHUNK_SIZE;

// ---------- Configuration ----------

#[derive(Clone, Copy, Debug)]
pub struct WorldGenConfig {
    pub seed: u64,
    pub sea_level: i32,
    pub base_height: f32,
    pub height_amplitude: f32,
    pub cave_threshold: f32,
    pub caves_enabled: bool,
}

impl Default for WorldGenConfig {
    fn default() -> Self {
        Self {
            seed: 0,
            sea_level: 48,
            base_height: 52.0,
            height_amplitude: 30.0,
            cave_threshold: 0.13,
            caves_enabled: true,
        }
    }
}

// ---------- Chunk ----------

#[derive(Clone, Debug)]
pub struct Chunk {
    pub x: i32,
    pub z: i32,
    pub blocks: Vec<u8>,
    pub heightmap: Vec<u16>,
    pub biomes: Vec<u8>,
}

impl Chunk {
    pub fn new(x: i32, z: i32) -> Self {
        Self {
            x,
            z,
            blocks: vec![AIR; CHUNK_SIZE * WORLD_HEIGHT * CHUNK_SIZE],
            heightmap: vec![0u16; COLUMN_COUNT],
            biomes: vec![0u8; COLUMN_COUNT],
        }
    }

    pub fn index(x: usize, y: usize, z: usize) -> usize {
        y * COLUMN_COUNT + z * CHUNK_SIZE + x
    }

    pub fn set_block(&mut self, x: usize, y: usize, z: usize, block: u8) {
        self.blocks[Self::index(x, y, z)] = block;
    }

    pub fn get_block(&self, x: usize, y: usize, z: usize) -> Option<u8> {
        if x >= CHUNK_SIZE || z >= CHUNK_SIZE || y >= WORLD_HEIGHT {
            return None;
        }
        Some(self.blocks[Self::index(x, y, z)])
    }
}

// ---------- Terrain Generator ----------

pub struct TerrainGenerator {
    config: WorldGenConfig,
}

impl TerrainGenerator {
    pub fn new(seed: u64) -> Self {
        Self {
            config: WorldGenConfig {
                seed,
                ..Default::default()
            },
        }
    }

    pub fn with_config(config: WorldGenConfig) -> Self {
        Self { config }
    }

    pub fn seed(&self) -> u64 {
        self.config.seed
    }

    /// Generate terrain height at world coordinates (x, z).
    /// Combines: Continental fBm + Hills fBm + Ridged Multifractal mountains.
    pub fn terrain_height(&self, x: f64, z: f64) -> f32 {
        // --- 1. Continental: base geral do mundo (baixa frequência) ---
        let continental = os_fbm_2d(
            x * 0.004, z * 0.004,
            5,
            self.config.seed as i32,
            0.5,
        );

        // --- 2. Colinas: detalhe médio ---
        let hills = os_fbm_2d(
            x * 0.018, z * 0.018,
            4,
            self.config.seed.wrapping_add(0x9137) as i32,
            0.5,
        );

        // --- 3. Montanhas: Ridged Multifractal (picos e cristas afiadas) ---
        let ridges = os_ridged_2d(
            x * 0.009, z * 0.009,
            4,
            self.config.seed.wrapping_add(0xB529) as i32,
        );

        // Máscara de montanha: só aplica onde o ridged é alto
        let mountain_mask = ((ridges - 0.15) * 2.2).clamp(0.0, 1.0);

        // --- Combinação final ---
        let mut height = self.config.base_height
            + continental * self.config.height_amplitude
            + hills * 10.0
            + mountain_mask * 32.0;

        height = height.clamp(5.0, 112.0);
        height
    }

    /// Determine biome at a given position based on height, temperature, moisture.
    pub fn biome_at(&self, x: f64, z: f64, height: f32) -> u8 {
        let temperature = os_noise_2d(
            x * 0.002, z * 0.002,
            self.config.seed.wrapping_add(0x7731) as i32,
        );

        let moisture = os_noise_2d(
            x * 0.003, z * 0.003,
            self.config.seed.wrapping_add(0xD1B5) as i32,
        );

        let ridges = os_ridged_2d(x * 0.009, z * 0.009, 4, self.config.seed.wrapping_add(0xB529) as i32);
        let mountain_mask = ((ridges - 0.15) * 2.2).clamp(0.0, 1.0);

        if height < (self.config.sea_level as f32) - 2.0 {
            OCEAN
        } else if height <= (self.config.sea_level as f32) + 3.0 {
            BEACH
        } else if mountain_mask > 0.65 {
            MOUNTAIN
        } else if temperature > 0.30 && moisture < -0.10 {
            DRY
        } else if moisture > 0.30 {
            WET
        } else {
            PLAINS
        }
    }

    /// Check if a position should be a cave (3D cave generation).
    /// Depends on global X, Y, Z coordinates - continuous between chunks.
    pub fn is_cave(&self, x: f64, y: f64, z: f64, surface: f32) -> bool {
        if y <= 5.0 || y >= surface as f64 - 5.0 {
            return false;
        }
        if !self.config.caves_enabled {
            return false;
        }

        let cave_a = os_noise_3d(
            x * 0.045, y * 0.055, z * 0.045,
            self.config.seed.wrapping_add(0xE703) as i32,
        );

        let cave_b = os_noise_3d(
            x * 0.085, y * 0.075, z * 0.085,
            self.config.seed.wrapping_add(0x8EBC) as i32,
        );

        cave_a.abs() < self.config.cave_threshold && cave_b.abs() < 0.72
    }

    /// Generate a complete chunk at (chunk_x, chunk_z).
    pub fn generate_chunk(&self, chunk_x: i32, chunk_z: i32) -> Chunk {
        let mut chunk = Chunk::new(chunk_x, chunk_z);

        // Generate columns in parallel for each XZ position
        let column_data: Vec<(usize, f64, f64, f32, u8)> = (0..COLUMN_COUNT)
            .map(|i| {
                let local_x = (i % CHUNK_SIZE) as i32;
                let local_z = (i / CHUNK_SIZE) as i32;

                let world_x = chunk_x * 16 + local_x;
                let world_z = chunk_z * 16 + local_z;

                let xf = world_x as f64;
                let zf = world_z as f64;

                let height = self.terrain_height(xf, zf);
                let biome = self.biome_at(xf, zf, height);

                (i, xf, zf, height, biome)
            })
            .collect();

        // Fill blocks for each column
        for (col_idx, xf, zf, height, biome) in column_data {
            let local_x = (col_idx % CHUNK_SIZE) as i32;
            let local_z = (col_idx / CHUNK_SIZE) as i32;
            let surface = height as usize;
            let surface_idx = surface;

            chunk.heightmap[col_idx] = surface as u16;
            chunk.biomes[col_idx] = biome;

            for y in 0..WORLD_HEIGHT {
                let yi = y as i32;

                let mut block = if y > surface_idx {
                    AIR
                } else if y == surface_idx {
                    biome
                } else if y + 4 >= surface_idx {
                    DIRT
                } else {
                    STONE
                };

                // 3D caves: depend on global X, Y, Z - continuous between chunks
                if self.config.caves_enabled && y > 5 && y + 5 < surface_idx {
                    if self.is_cave(xf, y as f64, zf, height) {
                        block = AIR;
                    }
                }

                // Water up to sea level
                if yi > surface_idx as i32 && yi <= self.config.sea_level {
                    block = OCEAN;
                }

                chunk.set_block(local_x as usize, y, local_z as usize, block);
            }
        }

        chunk
    }

    /// Generate multiple chunks in parallel.
    pub fn generate_chunks(&self, coords: &[(i32, i32)]) -> Vec<Chunk> {
        coords
            .iter()
            .map(|&(x, z)| self.generate_chunk(x, z))
            .collect()
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_terrain_height_range() {
        let generator = TerrainGenerator::new(12345);
        let h = generator.terrain_height(100.0, 100.0);
        assert!(h >= 5.0 && h <= 112.0, "Height out of range: {}", h);
    }

    #[test]
    fn test_determinism() {
        let generator1 = TerrainGenerator::new(12345);
        let generator2 = TerrainGenerator::new(12345);
        let h1 = generator1.terrain_height(50.0, 50.0);
        let h2 = generator2.terrain_height(50.0, 50.0);
        assert_eq!(h1, h2, "Same seed must produce same height");
    }

    #[test]
    fn test_chunk_generation() {
        let generator = TerrainGenerator::new(12345);
        let chunk = generator.generate_chunk(0, 0);
        assert_eq!(chunk.blocks.len(), CHUNK_SIZE * WORLD_HEIGHT * CHUNK_SIZE);
        assert_eq!(chunk.heightmap.len(), COLUMN_COUNT);
        assert_eq!(chunk.biomes.len(), COLUMN_COUNT);
    }

    #[test]
    fn test_cave_consistency() {
        let generator = TerrainGenerator::new(12345);
        // Same coordinates should give same cave result
        let c1 = generator.is_cave(10.0, 20.0, 10.0, 50.0);
        let c2 = generator.is_cave(10.0, 20.0, 10.0, 50.0);
        assert_eq!(c1, c2);
    }
}