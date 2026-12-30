package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelsClientBackendMut (1 methods).
 */
public interface LevelsClientBackendMut {
    /** Side: client | Area: levels | Rust: {@code fn level_set_client_break_progress( &mut self, level: LevelRef, breaker: i32, pos: [i32; 3], progress: i32, ) -> bool;} */
    Object level_set_client_break_progress(Object... args);
}
