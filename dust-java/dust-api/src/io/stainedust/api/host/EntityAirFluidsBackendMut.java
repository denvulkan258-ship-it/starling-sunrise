package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityAirFluidsBackendMut (1 methods).
 */
public interface EntityAirFluidsBackendMut {
    /** Side: server | Area: entity_air_fluids | Rust: {@code fn entity_set_air_supply(&mut self, entity: EntityRef, air: i32) -> bool;} */
    Object entity_set_air_supply(Object... args);
}
