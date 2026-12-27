package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityPositionClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Client arm of [`EntityRef::set_pos`].
 * Metodo: entity_set_pos  |  assinatura: fn entity_set_pos(&mut self, entity: EntityRef, pos: [f64; 3]) -> Result<(), MoveWriteError>;
 */
@SideAnnotation(Side.CLIENT)
public interface EntityPositionClientBackendMut extends Host {
    // entity_set_pos fn entity_set_pos(&mut self, entity: EntityRef, pos: [f64; 3]) -> Result<(), MoveWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}