package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTickingClientBackendMut (1 methods).
 */
public interface LevelTickingClientBackendMut {
    /** Side: client | Area: level_ticking | Rust: {@code fn with_level_random(&mut self, level: LevelRef, draw: RandomDraw<'_>);} */
    Object with_level_random(Object... args);
}
