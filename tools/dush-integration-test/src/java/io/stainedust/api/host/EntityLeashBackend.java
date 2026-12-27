package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityLeashBackend do Sunrise (espelho DUSH).
 * Side: server. The live holder of a mob's or boat's lead (`Leashable.getLeashHolder`), or `Unleashed` when no lead exists. `None` means an entity that takes no lead, or that the entity, holder or saved
 * Metodo: entity_leash_holder  |  assinatura: fn entity_leash_holder(&self, entity: EntityRef) -> Option<LeashHolder>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityLeashBackend extends Host {
    // entity_leash_holder fn entity_leash_holder(&self, entity: EntityRef) -> Option<LeashHolder>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}