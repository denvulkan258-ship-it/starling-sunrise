package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MinecartsServerHost do Sunrise (espelho DUSH).
 * Side: server. Narrows an entity to a minecart of any kind, or None for another kind of entity, a stale handle, a client, or an entity held out of storage.
 * Metodo: minecart  |  assinatura: fn minecart(&self, entity: EntityRef) -> Option<MinecartRef>;
 */
@SideAnnotation(Side.SERVER)
public interface MinecartsServerHost extends Host {
    // minecart fn minecart(&self, entity: EntityRef) -> Option<MinecartRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}