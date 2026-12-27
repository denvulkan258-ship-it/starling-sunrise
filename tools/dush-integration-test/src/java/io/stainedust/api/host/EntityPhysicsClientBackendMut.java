package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityPhysicsClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Client arm of [`EntityRef::reset_fall_distance`].
 * Metodo: entity_reset_fall_distance  |  assinatura: fn entity_reset_fall_distance(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;
 */
@SideAnnotation(Side.CLIENT)
public interface EntityPhysicsClientBackendMut extends Host {
    // entity_reset_fall_distance fn entity_reset_fall_distance(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}