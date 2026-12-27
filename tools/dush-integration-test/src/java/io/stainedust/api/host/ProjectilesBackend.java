package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ProjectilesBackend do Sunrise (espelho DUSH).
 * Side: server. `Projectile.getOwner`: the owner as a resolved entity. None for no owner, one that is gone or in another level, or a stale handle.
 * Metodo: projectile_owner  |  assinatura: fn projectile_owner(&self, projectile: ProjectileRef) -> Option<EntityRef>;
 */
@SideAnnotation(Side.SERVER)
public interface ProjectilesBackend extends Host {
    // projectile_owner fn projectile_owner(&self, projectile: ProjectileRef) -> Option<EntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}