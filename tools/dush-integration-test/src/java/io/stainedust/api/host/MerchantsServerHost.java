package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MerchantsServerHost do Sunrise (espelho DUSH).
 * Side: server. Narrows an entity to a villager or wandering trader, or None for another kind, a stale handle, or a client.
 * Metodo: merchant  |  assinatura: fn merchant(&self, entity: EntityRef) -> Option<MerchantRef>;
 */
@SideAnnotation(Side.SERVER)
public interface MerchantsServerHost extends Host {
    // merchant fn merchant(&self, entity: EntityRef) -> Option<MerchantRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}