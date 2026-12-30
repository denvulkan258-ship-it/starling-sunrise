package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelLightBackendMut (2 methods).
 */
public interface LevelLightBackendMut {
    /** Side: server | Area: level_light | Rust: {@code fn level_check_light(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_check_light(Object... args);

    /** Side: server | Area: level_light | Rust: {@code fn level_relight_chunks( &mut self, level: LevelRef, chunks: &[[i32; 2]], ) -> Result<u32, ChunkRefusal>;} */
    Object level_relight_chunks(Object... args);
}
