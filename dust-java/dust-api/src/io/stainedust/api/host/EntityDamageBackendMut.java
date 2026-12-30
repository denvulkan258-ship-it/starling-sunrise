package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityDamageBackendMut (5 methods).
 */
public interface EntityDamageBackendMut {
    /** Side: server | Area: entity_damage | Rust: {@code fn entity_roll_death_loot( &mut self, entity: EntityRef, table: Option<&Identifier>, source: LootDamageSource<'_>, last_damage_player: Option<PlayerRef>, ) -> Result<Vec<ItemStack>, DeathLootError>;} */
    Object entity_roll_death_loot(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_set_invulnerable(&mut self, entity: EntityRef, invulnerable: bool) -> bool;} */
    Object entity_set_invulnerable(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_set_damage_cooldown_time(&mut self, entity: EntityRef, ticks: i32) -> bool;} */
    Object entity_set_damage_cooldown_time(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_set_invulnerable_time(&mut self, entity: EntityRef, ticks: i32) -> bool;} */
    Object entity_set_invulnerable_time(Object... args);

    /** Side: server | Area: entity_damage | Rust: {@code fn entity_hurt( &mut self, entity: EntityRef, damage_type: &str, amount: f32, direct: Option<EntityRef>, causing: Option<EntityRef>, ) -> Option<bool>;} */
    Object entity_hurt(Object... args);
}
