package io.stainedust.api.host;

/**
 * Sunrise host area interface: ProjectilesServerHost (3 methods).
 */
public interface ProjectilesServerHost {
    /** Side: server | Area: projectiles | Rust: {@code fn spawn_projectile_from_rotation( &mut self, owner: LivingRef, entity_type: &Identifier, stack: &ItemStack, offset: f32, power: f32, inaccuracy: f32, ) -> Option<ProjectileRef>;} */
    Object spawn_projectile_from_rotation(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn projectile(&self, entity: EntityRef) -> Option<ProjectileRef>;} */
    Object projectile(Object... args);

    /** Side: server | Area: projectiles | Rust: {@code fn fishing_hook(&self, entity: EntityRef) -> Option<FishingHookRef>;} */
    Object fishing_hook(Object... args);
}
