package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityDamageBackend (6 methods).
 */
public interface EntityDamageBackend {
    /** Side: server | Area: entity_damage | Rust: {@code fn entity_permanently_invulnerable(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_permanently_invulnerable(Object... args);

    /** Side: both | Area: entity_damage | Rust: {@code fn entity_invulnerable_time(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_invulnerable_time(Object... args);

    /** Side: both | Area: entity_damage | Rust: {@code fn entity_damage_cooldown_time(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_damage_cooldown_time(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_invulnerable_to_damage(&self, entity: EntityRef, damage_type: &str) -> Option<bool>;} */
    Object entity_invulnerable_to_damage(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_entities_team_damage_allowed( &self, entity: EntityRef, source: EntityRef, ) -> Option<bool>;} */
    Object entity_entities_team_damage_allowed(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_invulnerable_to_piercing_weapon(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_invulnerable_to_piercing_weapon(Object... args);
}
