package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ProjectilesBackendMut do Sunrise (espelho DUSH).
 * Side: server. `Projectile.setOwner`. False for a stale projectile or owner, or an owner that is a fishing hook (a trident a player threw takes a player only). Does not touch `leftOwner`.
 * Metodo: projectile_set_owner  |  assinatura: fn projectile_set_owner(&mut self, projectile: ProjectileRef, owner: Option<EntityRef>) -> bool; /// Side: server. /// `Projectile.deflect(deflection, by, newOwner, byAttack, power)`, with /// `power` per axis, through `Projectile::deflect` for the projectile list /// (the engine path gameplay uses). `REVERSE` draws one float from the /// projectile's own random; `AIM_DEFLECT` uses `by`'s look and /// `MOMENTUM_DEFLECT` its normalized known speed, and both change nothing /// without `by`. The new owner is set, then `onDeflection`: a hurting /// projectile's acceleration power is 0.1 by an attack, else halved. A /// wind charge refuses for its first five ticks, with no change and no /// draw. A trident a player threw and a rocket turn the same way (no /// acceleration power). False, and nothing changed, for a stale projectile, /// `by` or owner, a non-finite power or a refusal. fn projectile_deflect( &mut self, projectile: ProjectileRef, deflection: Deflection, by: Option<EntityRef>, new_owner: Option<EntityRef>, by_attack: bool, power: [f64; 3], ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface ProjectilesBackendMut extends Host {
    // projectile_set_owner fn projectile_set_owner(&mut self, projectile: ProjectileRef, owner: Option<EntityRef>) -> bool; /// Side: server. /// `Projectile.deflect(deflection, by, newOwner, byAttack, power)`, with /// `power` per axis, through `Projectile::deflect` for the projectile list /// (the engine path gameplay uses). `REVERSE` draws one float from the /// projectile's own random; `AIM_DEFLECT` uses `by`'s look and /// `MOMENTUM_DEFLECT` its normalized known speed, and both change nothing /// without `by`. The new owner is set, then `onDeflection`: a hurting /// projectile's acceleration power is 0.1 by an attack, else halved. A /// wind charge refuses for its first five ticks, with no change and no /// draw. A trident a player threw and a rocket turn the same way (no /// acceleration power). False, and nothing changed, for a stale projectile, /// `by` or owner, a non-finite power or a refusal. fn projectile_deflect( &mut self, projectile: ProjectileRef, deflection: Deflection, by: Option<EntityRef>, new_owner: Option<EntityRef>, by_attack: bool, power: [f64; 3], ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}