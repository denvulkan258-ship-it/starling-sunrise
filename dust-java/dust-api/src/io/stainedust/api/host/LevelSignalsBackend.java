package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelSignalsBackend (6 methods).
 */
public interface LevelSignalsBackend {
    /** Side: server | Area: level_signals | Rust: {@code fn level_is_redstone_conductor(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_is_redstone_conductor(Object... args);

    /** Side: server | Area: level_signals | Rust: {@code fn level_signal(&self, level: LevelRef, pos: [i32; 3], direction: Direction) -> Option<i32>;} */
    Object level_signal(Object... args);

    /** Side: server | Area: level_signals | Rust: {@code fn level_direct_signal( &self, level: LevelRef, pos: [i32; 3], direction: Direction, ) -> Option<i32>;} */
    Object level_direct_signal(Object... args);

    /** Side: server | Area: level_signals | Rust: {@code fn level_direct_signal_to(&self, level: LevelRef, pos: [i32; 3]) -> Option<i32>;} */
    Object level_direct_signal_to(Object... args);

    /** Side: server | Area: level_signals | Rust: {@code fn level_best_neighbor_signal(&self, level: LevelRef, pos: [i32; 3]) -> Option<i32>;} */
    Object level_best_neighbor_signal(Object... args);

    /** Side: server | Area: level_signals | Rust: {@code fn level_has_neighbor_signal(&self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_has_neighbor_signal(Object... args);
}
