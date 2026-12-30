package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityFireFrostBackendMut (5 methods).
 */
public interface EntityFireFrostBackendMut {
    /** Side: server | Area: entity_fire_frost | Rust: {@code fn entity_set_fire_immunity(&mut self, entity: EntityRef, immune: bool) -> bool;} */
    Object entity_set_fire_immunity(Object... args);

    /** Side: server | Area: entity_fire_frost | Rust: {@code fn entity_set_remaining_fire_ticks(&mut self, entity: EntityRef, ticks: i32) -> bool;} */
    Object entity_set_remaining_fire_ticks(Object... args);

    /** Side: server | Area: entity_fire_frost | Rust: {@code fn entity_clear_fire(&mut self, entity: EntityRef) -> bool;} */
    Object entity_clear_fire(Object... args);

    /** Side: server | Area: entity_fire_frost | Rust: {@code fn entity_extinguish_fire(&mut self, entity: EntityRef) -> bool;} */
    Object entity_extinguish_fire(Object... args);

    /** Side: server | Area: entity_fire_frost | Rust: {@code fn entity_set_ticks_frozen(&mut self, entity: EntityRef, ticks: i32) -> bool;} */
    Object entity_set_ticks_frozen(Object... args);
}
