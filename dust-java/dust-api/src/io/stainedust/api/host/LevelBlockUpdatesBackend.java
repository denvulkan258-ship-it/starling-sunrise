package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelBlockUpdatesBackend (1 methods).
 */
public interface LevelBlockUpdatesBackend {
    /** Side: server | Area: level_block_updates | Rust: {@code fn level_capability_generation(&self, level: LevelRef, pos: [i32; 3]) -> Option<u64>;} */
    Object level_capability_generation(Object... args);
}
