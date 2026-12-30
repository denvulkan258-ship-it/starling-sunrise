package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTickingBackend (3 methods).
 */
public interface LevelTickingBackend {
    /** Side: server | Area: level_ticking | Rust: {@code fn level_in_place(&self, level: LevelRef) -> bool;} */
    Object level_in_place(Object... args);

    /** Side: server | Area: level_ticking | Rust: {@code fn level_entity_ticking(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_entity_ticking(Object... args);

    /** Side: server | Area: level_ticking | Rust: {@code fn level_should_tick_blocks_at(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_should_tick_blocks_at(Object... args);
}
