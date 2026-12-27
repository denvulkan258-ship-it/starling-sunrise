package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityRidingBackend do Sunrise (espelho DUSH).
 * Side: both. What the entity rides (`Entity.getVehicle`): `None` when it rides nothing, its actual vehicle is retained off-level and has no resident handle, or the supplied handle is stale. `is_passeng
 * Metodo: entity_vehicle  |  assinatura: fn entity_vehicle(&self, entity: EntityRef) -> Option<EntityRef>;
 */
@SideAnnotation(Side.BOTH)
public interface EntityRidingBackend extends Host {
    // entity_vehicle fn entity_vehicle(&self, entity: EntityRef) -> Option<EntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}