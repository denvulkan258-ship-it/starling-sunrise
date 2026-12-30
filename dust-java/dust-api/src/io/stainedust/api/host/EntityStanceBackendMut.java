package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityStanceBackendMut (1 methods).
 */
public interface EntityStanceBackendMut {
    /** Side: server | Area: entity_stance | Rust: {@code fn entity_set_sprinting(&mut self, entity: EntityRef, sprinting: bool) -> bool;} */
    Object entity_set_sprinting(Object... args);
}
