package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityFlagsBackend (4 methods).
 */
public interface EntityFlagsBackend {
    /** Side: server | Area: entity_flags | Rust: {@code fn entity_is_silent(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_silent(Object... args);

    /** Side: server | Area: entity_flags | Rust: {@code fn entity_glowing(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_glowing(Object... args);

    /** Side: server | Area: entity_flags | Rust: {@code fn entity_no_gravity(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_no_gravity(Object... args);

    /** Side: server | Area: entity_flags | Rust: {@code fn entity_is_invisible(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_invisible(Object... args);
}
