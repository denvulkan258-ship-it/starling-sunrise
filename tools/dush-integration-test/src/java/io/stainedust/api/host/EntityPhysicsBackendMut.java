package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityPhysicsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Server arm of [`EntityRef::reset_fall_distance`]: forgets accumulated fall distance.
 * Metodo: entity_reset_fall_distance  |  assinatura: fn entity_reset_fall_distance(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityPhysicsBackendMut extends Host {
    // entity_reset_fall_distance fn entity_reset_fall_distance(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}