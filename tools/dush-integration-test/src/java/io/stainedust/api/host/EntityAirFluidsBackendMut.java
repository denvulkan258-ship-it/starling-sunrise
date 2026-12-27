package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityAirFluidsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets the entity's air (`Entity.setAirSupply`).
 * Metodo: entity_set_air_supply  |  assinatura: fn entity_set_air_supply(&mut self, entity: EntityRef, air: i32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityAirFluidsBackendMut extends Host {
    // entity_set_air_supply fn entity_set_air_supply(&mut self, entity: EntityRef, air: i32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}