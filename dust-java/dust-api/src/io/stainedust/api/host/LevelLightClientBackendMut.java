package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelLightClientBackendMut (1 methods).
 */
public interface LevelLightClientBackendMut {
    /** Side: client | Area: level_light | Rust: {@code fn level_check_light(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_check_light(Object... args);
}
