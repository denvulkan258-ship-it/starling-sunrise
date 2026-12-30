package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityFireFrostBackend (4 methods).
 */
public interface EntityFireFrostBackend {
    /** Side: both | Area: entity_fire_frost | Rust: {@code fn entity_is_on_fire(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_on_fire(Object... args);

    /** Side: both | Area: entity_fire_frost | Rust: {@code fn entity_fire_immune(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_fire_immune(Object... args);

    /** Side: server | Area: entity_fire_frost | Rust: {@code fn entity_fire_ticks(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_fire_ticks(Object... args);

    /** Side: both | Area: entity_fire_frost | Rust: {@code fn entity_ticks_frozen(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_ticks_frozen(Object... args);
}
