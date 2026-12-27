package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityLeashBackendMut do Sunrise (espelho DUSH).
 * Side: server. Gives the holder the mob's or boat's lead (`Leashable.setLeashedTo`): the entity lets go of any other holder and gets off its vehicle, where a mod's `mob_ride` lets it. As there, neither
 * Metodo: entity_leash_to  |  assinatura: fn entity_leash_to(&mut self, entity: EntityRef, holder: EntityRef) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityLeashBackendMut extends Host {
    // entity_leash_to fn entity_leash_to(&mut self, entity: EntityRef, holder: EntityRef) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}