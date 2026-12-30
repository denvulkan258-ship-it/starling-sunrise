package io.stainedust.api.host;

/**
 * Sunrise host area interface: WorldOitPassDrawContext (2 methods).
 */
public interface WorldOitPassDrawContext {
    /** Side: server | Area: draw | Rust: {@code fn oit_stage(&self) -> OitStage;} */
    Object oit_stage(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw(&mut self, batch: PreparedWorldDraw) -> Result<(), PreparedWorldDrawError>;} */
    Object draw(Object... args);
}
