package io.stainedust.api.host;

/**
 * Sunrise host area interface: Profiles (2 methods).
 */
public interface Profiles {
    /** Side: server | Area: services | Rust: {@code fn resolve_name(&self, name: &str) -> ProfileResolution;} */
    Object resolve_name(Object... args);

    /** Side: server | Area: services | Rust: {@code fn resolve_id(&self, uuid: u128) -> ProfileResolution;} */
    Object resolve_id(Object... args);
}
