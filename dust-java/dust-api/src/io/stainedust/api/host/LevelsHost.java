package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelsHost (2 methods).
 */
public interface LevelsHost {
    /** Side: both | Area: levels | Rust: {@code fn is_loaded(&self, id: &str) -> bool;} */
    Object is_loaded(Object... args);

    /** Side: both | Area: levels | Rust: {@code fn chunk(&self, level: LevelRef, pos: [i32; 2]) -> Option<ChunkRef>;} */
    Object chunk(Object... args);
}
