package io.stainedust.api.host;

/**
 * Sunrise host area interface: ProjectilesBackendMut (5 methods).
 */
public interface ProjectilesBackendMut {
    /** Side: server | Area: projectiles | Rust: {@code fn projectile_set_owner(&mut self, projectile: ProjectileRef, owner: Option<EntityRef>) -> bool; /// Side: server. /// `Projectile.deflect(deflection, by, newOwner, byAttack, power)`, with /// `power` per axis, through `Projectile::deflect` for the projectile list /// (the engine path gameplay uses). `REVERSE` draws one float from the /// projectile's own random; `AIM_DEFLECT` uses `by`'s look and /// `MOMENTUM_DEFLECT` its normalized known speed, and both change nothing /// without `by`. The new owner is set, then `onDeflection`: a hurting /// projectile's acceleration power is 0.1 by an attack, else halved. A /// wind charge refuses for its first five ticks, with no change and no /// draw. A trident a player threw and a rocket turn the same way (no /// acceleration power). False, and nothing changed, for a stale projectile, /// `by` or owner, a non-finite power or a refusal. fn projectile_deflect( &mut self, projectile: ProjectileRef, deflection: Deflection, by: Option<EntityRef>, new_owner: Option<EntityRef>, by_attack: bool, power: [f64; 3], ) -> bool;} */
    Object projectile_set_owner(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_set_pickup(&mut self, projectile: ProjectileRef, pickup: ArrowPickup) -> bool;} */
    Object projectile_set_pickup(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_set_pierce_level( &mut self, projectile: ProjectileRef, level: i8, ) -> Result<(), PierceLevelError>;} */
    Object projectile_set_pierce_level(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_set_base_damage(&mut self, projectile: ProjectileRef, damage: f64) -> bool;} */
    Object projectile_set_base_damage(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile_set_critical(&mut self, projectile: ProjectileRef, critical: bool) -> bool;} */
    Object projectile_set_critical(Object... args);
}
