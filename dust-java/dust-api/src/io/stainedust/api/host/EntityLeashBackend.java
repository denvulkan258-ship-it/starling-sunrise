package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityLeashBackend (1 methods).
 */
public interface EntityLeashBackend {
    /** Side: server | Area: entity_leash | Rust: {@code fn entity_leash_holder(&self, entity: EntityRef) -> Option<LeashHolder>;} */
    Object entity_leash_holder(Object... args);
}
