package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MobsServerHost do Sunrise (espelho DUSH).
 * Side: server. The entity as the ender dragon, or None for another kind, a stale handle or a client.
 * Metodo: dragon  |  assinatura: fn dragon(&self, entity: EntityRef) -> Option<DragonRef>;
 */
@SideAnnotation(Side.SERVER)
public interface MobsServerHost extends Host {
    // dragon fn dragon(&self, entity: EntityRef) -> Option<DragonRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}