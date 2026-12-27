package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MobsHost do Sunrise (espelho DUSH).
 * Side: both. The entity as a vanilla Mob: a mob or the ender dragon. Players, armor stands, stale handles and clients are rejected. Mobs taken out for ticking are unavailable.
 * Metodo: mob  |  assinatura: fn mob(&self, entity: EntityRef) -> Option<MobRef>;
 */
@SideAnnotation(Side.BOTH)
public interface MobsHost extends Host {
    // mob fn mob(&self, entity: EntityRef) -> Option<MobRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}