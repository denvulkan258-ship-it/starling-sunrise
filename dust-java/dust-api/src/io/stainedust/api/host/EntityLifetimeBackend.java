package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityLifetimeBackend (4 methods).
 */
public interface EntityLifetimeBackend {
    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_added_to_level(&self, entity: EntityRef) -> bool;} */
    Object entity_added_to_level(Object... args);

    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_portal_cooldown(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_portal_cooldown(Object... args);

    /** Side: both | Area: entity_lifetime | Rust: {@code fn entity_tick_count(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_tick_count(Object... args);

    /** Side: both | Area: entity_lifetime | Rust: {@code fn entity_is_alive(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_alive(Object... args);
}
