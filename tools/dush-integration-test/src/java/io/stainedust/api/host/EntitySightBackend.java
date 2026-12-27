package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntitySightBackend do Sunrise (espelho DUSH).
 * Side: both. The height of the entity's eyes above its feet (`Entity.getEyeHeight`). On a client, the local player's predicted dimensions or a tracked entity's own copy.
 * Metodo: entity_eye_height  |  assinatura: fn entity_eye_height(&self, entity: EntityRef) -> Option<f64>;
 */
@SideAnnotation(Side.BOTH)
public interface EntitySightBackend extends Host {
    // entity_eye_height fn entity_eye_height(&self, entity: EntityRef) -> Option<f64>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}