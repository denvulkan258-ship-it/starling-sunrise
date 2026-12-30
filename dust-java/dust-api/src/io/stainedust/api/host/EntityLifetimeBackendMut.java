package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityLifetimeBackendMut (5 methods).
 */
public interface EntityLifetimeBackendMut {
    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_discard(&mut self, entity: EntityRef) -> bool;} */
    Object entity_discard(Object... args);

    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_remove(&mut self, entity: EntityRef, reason: RemovalReason) -> bool;} */
    Object entity_remove(Object... args);

    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_kill(&mut self, entity: EntityRef) -> Result<bool, LevelWriteError>;} */
    Object entity_kill(Object... args);

    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_set_persistent( &mut self, entity: EntityRef, persistent: bool, ) -> Result<bool, LevelWriteError>;} */
    Object entity_set_persistent(Object... args);

    /** Side: server | Area: entity_lifetime | Rust: {@code fn entity_set_portal_cooldown(&mut self, entity: EntityRef, ticks: i32) -> bool;} */
    Object entity_set_portal_cooldown(Object... args);
}
