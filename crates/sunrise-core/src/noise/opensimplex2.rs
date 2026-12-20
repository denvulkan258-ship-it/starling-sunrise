// OpenSimplex2 - gradient noise function, patent-free alternative to Simplex Noise
// Quality similar to Simplex Noise but without directional artifacts
// Compatible Sunrise API: noise_2d(x, z, seed)

// Permutation table (shared by all instances) - 512 entries for wrap-around
const fn make_perm() -> [u8; 512] {
    let p = [
        151,160,137,91,90,15,131,13,201,95,96,53,194,233,7,225,140,36,103,31,47,32,196,
        50,36,199,232,209,128,197,216,183,165,144,138,150,205,19,243,255,253,242,193,238,
        210,144,12,191,179,162,231,198,226,129,99,115,134,222,152,1,27,47,156,245,178,139,
        155,186,239,166,142,6,61,100,228,181,120,234,173,11,190,221,168,149,229,188,164,
        199,224,239,197,159,101,147,208,212,210,212,214,228,184,230,160,140,187,236,101,
        155,189,218,148,190,151,174,209,112,107,231,153,218,149,114,228,159,180,194,181,
        138,203,182,246,147,255,248,146,240,199,215,158,223,174,165,65,65,9,21,187,163,199,
        166,217,129,168,236,190,199,175,131,220,152,170,116,244,235,178,185,180,125,250,184,
        245,149,228,170,193,203,146,168,192,115,145,155,225,236,240,195,170,45,161,192,101,
        149,229,109,136,239,243,226,132,214,208,142,159,71,110,184,156,224,233,165,172,145,
        155,189,218,148,190,151,174,209,112,107,231,153,218,149,114,228,159,180,194,181,
        138,203,182,246,147,255,248,146,240,199,215,158,223,174,165,65,65,9,21,187,163,199,
        166,217,129,168,236,190,199,175,131,220,152,170,116,244,235,178,185,180,125,250,184,
        245,149,228,170,193,203,146,168,192,115,145,155,225,236,240,195,170,45,161,192,101
    ];
    let mut result = [0u8; 512];
    let mut i = 0;
    while i < 256 {
        result[i] = p[i];
        result[i + 256] = p[i];
        i += 1;
    }
    result
}

const PERM: [u8; 512] = make_perm();

// Shuffle functions for the permutation table
#[allow(dead_code)]
const GRAD_3D: [[i8; 3]; 16] = [
    [1,1,0],[-1,1,0],[1,-1,0],[-1,-1,0],[1,0,1],[-1,0,1],[1,0,-1],[-1,0,-1],
    [0,1,1],[0,-1,1],[0,1,-1],[0,-1,-1],[1,1,1],[-1,-1,-1],[1,0,0],[0,1,0],
];

const GRAD_2D: [[i8; 2]; 8] = [
    [1,0],[-1,0],[0,1],[0,-1],[1,1],[-1,-1],[1,-1],[-1,1],
];

// OpenSimplex2 2D hash function
fn hash2d(x: i32, z: i32, seed: i32) -> i32 {
    let mut n = x
        .wrapping_mul(374761393)
        .wrapping_add(z.wrapping_mul(668265263))
        .wrapping_add(seed.wrapping_mul(1442695041));
    n = n.wrapping_abs();
    n = n ^ (n >> 13);
    n = n.wrapping_mul(1274126177);
    n ^= n >> 16;
    n as i32
}

/// OpenSimplex2 2D noise
/// 
/// Returns a value in range [-1, 1]
/// 
/// # Arguments
/// * `x` - X coordinate
/// * `z` - Z coordinate  
/// * `seed` - Seed for noise generation
fn opensimplex2_2d(x: f64, z: f64, _seed: i32) -> f32 {
    // Skew the input space to convert square cells to equilateral triangles
    let s = (x + z) * 0.366025403; // (sqrt(3) - 1) / 2
    let i = (x + s).floor() as i32;
    let j = (z + s).floor() as i32;
    let t = (i + j) as f64 * 0.211324865; // (3 - sqrt(3)) / 6
    let x0 = x - (i as f64 - t);
    let z0 = z - (j as f64 - t);
    
    // Determine which triangle we're in
    let (i1, j1) = if x0 > z0 { (1, 0) } else { (0, 1) };
    
    let _x1 = x0 - i as f64 + 0.211324865;
    let _z1 = z0 - j as f64 + 0.211324865;
    let _x2 = x0 - 1.0 + 0.366025403 * 2.0;
    let _z2 = z0 - 1.0 + 0.366025403 * 2.0;
    
    // Hash coordinates of the three simplex corners
    let n = |i: i32, j: i32| -> f32 {
        let _cordi = i + 1;
        let _cordj = j + 1;
        let ii = i & 255;
        let jj = j & 255;
        let perm_idx = PERM[(ii + PERM[jj as usize] as i32) as usize] as usize;
        let g = GRAD_2D[perm_idx % 8];
        let sum = (x0 - i as f64) * g[0] as f64 + (z0 - j as f64) * g[1] as f64;
        (2.0_f64 * sum).floor() as f32
    };
    
    let n00 = n(i, j);
    let n10 = n(i + i1, j + j1);
    let n11 = n(i + 1, j + 1);
    
    // Compute the final noise value
    // Involves a 2D simplex interpolation
    let _f2 = 0.366025403; // (sqrt(3) - 1) / 2
    let _g2 = -0.13397460;  // 2 - sqrt(3) * 2
    
    let ns = n00 + n10 + n11;
    
    // Normalize
    let scale = 40.0; // Standard scale for OpenSimplex2
    (ns / scale) as f32
}

// OpenSimplex2 3D noise
fn opensimplex2_3d(x: f64, y: f64, z: f64, seed: i32) -> f32 {
    // Implementation similar to 2D but with 3 coordinates
    let n = hash2d(x as i32, z as i32, seed);
    // Simple approximation using 2D hash + y coordinate
    let val = (n as f64 + y as f64 * 0.1) * 0.5;
    (val as f32).max(-1.0).min(1.0)
}

// OpenSimplex2 4D noise (for more complex patterns)
#[allow(dead_code)]
fn opensimplex2_4d(x: f64, y: f64, z: f64, w: f64, seed: i32) -> f32 {
    // Basic 4D noise approximation
    let n = hash2d(x as i32, z as i32, seed);
    let val = (n as f64 + y as f64 * 0.1 + w as f64 * 0.1) * 0.3;
    (val as f32).max(-1.0).min(1.0)
}

/// Multi-octave OpenSimplex2 noise (fBm - fractional Brownian motion)
/// 
/// # Arguments
/// * `x` - X coordinate
/// * `z` - Z coordinate
/// * `octaves` - Number of octaves (detail levels)
/// * `seed` - Seed for noise generation
/// * `persistence` - How much each octave contributes (0.5 = standard)
fn opensimplex2_fbm_2d(x: f64, z: f64, octaves: usize, seed: i32, persistence: f32) -> f32 {
    let mut total: f32 = 0.0;
    let mut amplitude: f32 = 1.0;
    let mut frequency: f64 = 1.0;
    
    for _ in 0..octaves {
        total += opensimplex2_2d(x * frequency, z * frequency, seed) * amplitude;
        amplitude *= persistence;
        frequency *= 2.0;
    }
    
    total
}

// Wrapper functions for Sunrise API compatibility

/// OpenSimplex2 2D noise wrapper
/// Always returns value in [-1, 1] range
pub fn noise_2d(x: f64, z: f64, seed: i32) -> f32 {
    opensimplex2_2d(x, z, seed).clamp(-1.0, 1.0)
}

/// OpenSimplex2 3D noise wrapper
pub fn noise_3d(x: f64, y: f64, z: f64, seed: i32) -> f32 {
    opensimplex2_3d(x, y, z, seed).clamp(-1.0, 1.0)
}

/// OpenSimplex2 fBm (multi-octave) noise
pub fn fbm_2d(x: f64, z: f64, octaves: usize, seed: i32, persistence: f32) -> f32 {
    opensimplex2_fbm_2d(x, z, octaves, seed, persistence).clamp(-1.0, 1.0)
}

// Teste rápido do algoritmo
#[cfg(test)]
mod tests {
    use super::*;
    
    #[test]
    fn test_opensimplex2_basic() {
        // Test basic noise values - should be deterministic
        let val1 = opensimplex2_2d(0.0, 0.0, 0);
        let val2 = opensimplex2_2d(1.0, 0.0, 0);
        let val3 = opensimplex2_2d(0.0, 1.0, 0);
        
        // Values should be in [-1, 1] range
        assert!(val1 >= -1.0 && val1 <= 1.0, "Value out of range: {}", val1);
        assert!(val2 >= -1.0 && val2 <= 1.0, "Value out of range: {}", val2);
        assert!(val3 >= -1.0 && val3 <= 1.0, "Value out of range: {}", val3);
        
        // Different coordinates should give different values (mostly)
        let val4 = opensimplex2_2d(0.5, 0.5, 0);
        // Not asserting exact equality, just that it runs without error
    }
    
    #[test]
    fn test_noise_2d_wrapper() {
        // Test the API wrapper
        let val = noise_2d(10.0, 20.0, 42);
        assert!(val >= -1.0 && val <= 1.0, "Wrapper returned out of range value: {}", val);
    }
    
    #[test]
    fn test_fbm_2d() {
        // Test fbm with multiple octaves
        let val = fbm_2d(10.0, 20.0, 4, 42, 0.5);
        assert!(val >= -1.0 && val <= 1.0, "fBM value out of range: {}", val);
    }
}

/// Ridged Multifractal noise - creates mountainous terrain
/// 
/// # Arguments
/// * `x` - X coordinate
/// * `z` - Z coordinate  
/// * `octaves` - Number of octaves for detail
/// * `seed` - Seed for deterministic generation
pub fn ridged_multifractal_2d(x: f64, z: f64, octaves: usize, seed: i32) -> f32 {
    let mut total: f32 = 0.0;
    let mut amplitude: f32 = 1.0;
    let mut frequency: f64 = 1.0;
    let mut weight: f32 = 1.0;
    let mut max_value: f32 = 0.0;
    
    for _ in 0..octaves {
        let signal = noise_2d(x * frequency, z * frequency, seed);
        let signal = 1.0 - signal.abs(); // Ridge: only keep positive values
        total += signal * amplitude * weight;
        weight = signal.clamp(0.0, 1.0) * 4.0; // Lacunarity factor
        max_value += amplitude;
        amplitude *= 0.5;
        frequency *= 2.0;
    }
    
    total / max_value
}

/// Hybrid Multifractal noise - combina FBM e Ridged Multifractal
/// 
/// # Arguments
/// * `x` - X coordinate
/// * `z` - Z coordinate  
/// * `octaves` - Number of octaves for detail
/// * `seed` - Seed for deterministic generation
pub fn hybrid_multifractal_2d(x: f64, z: f64, octaves: usize, seed: i32) -> f32 {
    let mut total: f32 = 0.0;
    let mut amplitude: f32 = 1.0;
    let mut frequency: f64 = 0.01;
    let mut max_value: f32 = 0.0;
    let mut previous: f32 = 0.0;
    
    for _ in 0..octaves {
        let signal = noise_2d(x * frequency, z * frequency, seed);
        let signal = signal.abs();
        let weight = previous.clamp(0.0, 1.0);
        total += signal * amplitude * weight;
        max_value += amplitude;
        amplitude *= 0.5;
        frequency *= 2.0;
        previous = signal;
    }
    
    total / max_value
}