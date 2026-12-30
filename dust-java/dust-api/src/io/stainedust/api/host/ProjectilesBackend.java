package io.stainedust.api.host;

/**
 * Sunrise host area interface: ProjectilesBackend (8 methods).
 */
public interface ProjectilesBackend {
    /** Side: server | Area: projectiles | Rust: {@code fn projectile_owner(&self, projectile: ProjectileRef) -> Option<EntityRef>;} */
    Object projectile_owner(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_pickup(&self, projectile: ProjectileRef) -> Option<ArrowPickup>;} */
    Object projectile_pickup(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_pierce_level(&self, projectile: ProjectileRef) -> Result<i8, PierceLevelError>;} */
    Object projectile_pierce_level(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_base_damage(&self, projectile: ProjectileRef) -> Option<f64>;} */
    Object projectile_base_damage(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_critical(&self, projectile: ProjectileRef) -> Option<bool>;} */
    Object projectile_critical(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn fishing_hook_player_owner(&self, hook: FishingHookRef) -> Option<EntityRef>;} */
    Object fishing_hook_player_owner(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn fishing_hook_hooked_in(&self, hook: FishingHookRef) -> Option<EntityRef>;} */
    Object fishing_hook_hooked_in(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn fishing_hook_open_water(&self, hook: FishingHookRef) -> Option<bool>;} */
    Object fishing_hook_open_water(Object... args);
}
