package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelEffectsClientBackendMut (2 methods).
 */
public interface LevelEffectsClientBackendMut {
    /** Side: client | Area: level_effects | Rust: {@code fn level_add_breaking_particles( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, face: Direction, ) -> Result<bool, LevelWriteError>;} */
    Object level_add_breaking_particles(Object... args);

    /** Side: client | Area: level_effects | Rust: {@code fn level_add_terrain_particle( &mut self, level: LevelRef, state: BlockState, source_pos: [i32; 3], at: [f64; 3], velocity: [f64; 3], ) -> Result<bool, LevelWriteError>;} */
    Object level_add_terrain_particle(Object... args);
}
