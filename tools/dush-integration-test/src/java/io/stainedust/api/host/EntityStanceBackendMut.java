package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityStanceBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets whether the entity sprints (`Entity.setSprinting`): a player's flag with the movement speed modifier `LivingEntity.setSprinting` adds or removes, or a mob's flag, which the mob's mo
 * Metodo: entity_set_sprinting  |  assinatura: fn entity_set_sprinting(&mut self, entity: EntityRef, sprinting: bool) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityStanceBackendMut extends Host {
    // entity_set_sprinting fn entity_set_sprinting(&mut self, entity: EntityRef, sprinting: bool) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}