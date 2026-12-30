package io.stainedust.api.host;

/**
 * Sunrise host area interface: RuntimeLevels (4 methods).
 */
public interface RuntimeLevels {
    /** Side: server | Area: services | Rust: {@code fn open(&mut self, id: &str, level: RuntimeLevel) -> Result<LevelRef, RuntimeLevelError>;} */
    Object open(Object... args);

    /** Side: server | Area: services | Rust: {@code fn unload(&mut self, id: &str) -> Result<(), RuntimeLevelError>;} */
    Object unload(Object... args);

    /** Side: server | Area: services | Rust: {@code fn delete(&mut self, id: &str) -> Result<(), RuntimeLevelError>;} */
    Object delete(Object... args);

    /** Side: server | Area: services | Rust: {@code fn is_open(&mut self, id: &str) -> bool;} */
    Object is_open(Object... args);
}
