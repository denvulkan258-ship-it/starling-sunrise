package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ProjectilesServerHost do Sunrise (espelho DUSH).
 * Side: server. `Projectile.spawnProjectileFromRotation` for a thrown item projectile: snowball, egg, pearl, potion, experience bottle, wind charge, or a registered mod thrown type. Constructs at the ow
 * Metodo: spawn_projectile_from_rotation  |  assinatura: fn spawn_projectile_from_rotation( &mut self, owner: LivingRef, entity_type: &Identifier, stack: &ItemStack, offset: f32, power: f32, inaccuracy: f32, ) -> Option<ProjectileRef>;
 */
@SideAnnotation(Side.SERVER)
public interface ProjectilesServerHost extends Host {
    // spawn_projectile_from_rotation fn spawn_projectile_from_rotation( &mut self, owner: LivingRef, entity_type: &Identifier, stack: &ItemStack, offset: f32, power: f32, inaccuracy: f32, ) -> Option<ProjectileRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}