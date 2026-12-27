package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityFireFrostBackend do Sunrise (espelho DUSH).
 * Side: both. `Entity.isOnFire`: not fire immune, and positive remaining fire ticks OR the client's synced shared flag 0. Every kind of entity, and every entity a client tracks. Reads this side's own im
 * Metodo: entity_is_on_fire  |  assinatura: fn entity_is_on_fire(&self, entity: EntityRef) -> Option<bool>;
 */
@SideAnnotation(Side.BOTH)
public interface EntityFireFrostBackend extends Host {
    // entity_is_on_fire fn entity_is_on_fire(&self, entity: EntityRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}