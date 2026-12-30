package io.stainedust.api.host;

/**
 * Sunrise host area interface: DrawClientHost (2 methods).
 */
public interface DrawClientHost {
    /** Side: client | Area: draw | Rust: {@code fn fluid_name(&self, fluid: &str) -> String;} */
    Object fluid_name(Object... args);

    /** Side: client | Area: draw | Rust: {@code fn bake_layer(&self, layer: &str) -> Option<ModelPart>;} */
    Object bake_layer(Object... args);
}
