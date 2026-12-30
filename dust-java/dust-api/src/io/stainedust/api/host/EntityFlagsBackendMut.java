package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityFlagsBackendMut (4 methods).
 */
public interface EntityFlagsBackendMut {
    /** Side: server | Area: entity_flags | Rust: {@code fn entity_set_silent(&mut self, entity: EntityRef, silent: bool) -> bool;} */
    Object entity_set_silent(Object... args);

    /** Side: server | Area: entity_flags | Rust: {@code fn entity_set_glowing(&mut self, entity: EntityRef, glowing: bool) -> bool;} */
    Object entity_set_glowing(Object... args);

    /** Side: server | Area: entity_flags | Rust: {@code fn entity_set_no_gravity(&mut self, entity: EntityRef, no_gravity: bool) -> bool;} */
    Object entity_set_no_gravity(Object... args);

    /** Side: server | Area: entity_flags | Rust: {@code fn entity_set_invisible(&mut self, entity: EntityRef, invisible: bool) -> bool;} */
    Object entity_set_invisible(Object... args);
}
