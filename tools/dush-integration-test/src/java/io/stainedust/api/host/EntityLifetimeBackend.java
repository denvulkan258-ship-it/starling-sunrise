package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityLifetimeBackend do Sunrise (espelho DUSH).
 * Side: server. Whether the entity is in its level: from when `entity_join_level` let it in (false while that hook runs for it and before) until it leaves or a mod removes it. Players, and the kinds tha
 * Metodo: entity_added_to_level  |  assinatura: fn entity_added_to_level(&self, entity: EntityRef) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityLifetimeBackend extends Host {
    // entity_added_to_level fn entity_added_to_level(&self, entity: EntityRef) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}