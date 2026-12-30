package io.stainedust.api.host;

/**
 * Sunrise host area interface: WorldPassDrawContext (1 methods).
 */
public interface WorldPassDrawContext {
    /** Side: server | Area: draw | Rust: {@code fn draw(&mut self, batch: PreparedWorldDraw) -> Result<(), PreparedWorldDrawError>;} */
    Object draw(Object... args);
}
