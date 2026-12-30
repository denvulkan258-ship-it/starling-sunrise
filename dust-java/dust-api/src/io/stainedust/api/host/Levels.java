package io.stainedust.api.host;

/**
 * Sunrise host area interface: Levels (1 methods).
 */
public interface Levels {
    /** Side: server | Area: services | Rust: {@code fn visit_levels( &self, visit: &mut dyn FnMut(LevelRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;} */
    Object visit_levels(Object... args);
}
