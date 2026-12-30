package io.stainedust.api.host;

/**
 * Sunrise host area interface: CameraDrawContext (2 methods).
 */
public interface CameraDrawContext {
    /** Side: server | Area: draw | Rust: {@code fn quad(&mut self, corners: [[f32; 3]; 4], argb: u32) -> bool;} */
    Object quad(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn sprite(&mut self, name: &str, corners: [[f32; 3]; 4], uv: [[f32; 2]; 4], argb: u32) -> bool;} */
    Object sprite(Object... args);
}
