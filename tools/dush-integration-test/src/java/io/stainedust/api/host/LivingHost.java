package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LivingHost do Sunrise (espelho DUSH).
 * Side: both. The entity as a living entity (vanilla's `LivingEntity`: a mob, a player, an armor stand or the dragon), or None for another kind or a stale handle. On a client, only the local player is o
 * Metodo: living  |  assinatura: fn living(&self, entity: EntityRef) -> Option<LivingRef>;
 */
@SideAnnotation(Side.BOTH)
public interface LivingHost extends Host {
    // living fn living(&self, entity: EntityRef) -> Option<LivingRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}