package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityDataClientBackend (1 methods).
 */
public interface EntityDataClientBackend {
    /** Side: client | Area: entity_data | Rust: {@code fn entity_client_nbt(&self, entity: EntityRef) -> Option<Compound>;} */
    Object entity_client_nbt(Object... args);
}
