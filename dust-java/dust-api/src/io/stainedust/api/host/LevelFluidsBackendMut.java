package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelFluidsBackendMut (1 methods).
 */
public interface LevelFluidsBackendMut {
    /** Side: server | Area: level_fluids | Rust: {@code fn level_fluid_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_fluid_tick(Object... args);
}
