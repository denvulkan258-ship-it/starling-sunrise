package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityFireFrostClientBackendMut (1 methods).
 */
public interface EntityFireFrostClientBackendMut {
    /** Side: client | Area: entity_fire_frost | Rust: {@code fn entity_set_client_fire_immunity(&mut self, entity: EntityRef, immune: bool) -> bool;} */
    Object entity_set_client_fire_immunity(Object... args);
}
