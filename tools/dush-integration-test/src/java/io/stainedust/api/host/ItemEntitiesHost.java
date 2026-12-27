package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemEntitiesHost do Sunrise (espelho DUSH).
 * Side: both. Narrows an entity to a dropped item, or None for another kind, a stale handle, a client, or an item temporarily taken out for ticking.
 * Metodo: item_entity  |  assinatura: fn item_entity(&self, entity: EntityRef) -> Option<ItemEntityRef>;
 */
@SideAnnotation(Side.BOTH)
public interface ItemEntitiesHost extends Host {
    // item_entity fn item_entity(&self, entity: EntityRef) -> Option<ItemEntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}