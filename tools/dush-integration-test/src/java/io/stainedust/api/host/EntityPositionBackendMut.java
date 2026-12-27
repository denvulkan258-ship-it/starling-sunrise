package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityPositionBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets the current body yaw in degrees (`LivingEntity.setYBodyRot`). It does not wrap the angle, teleport the entity, or force a packet. Silverfish and endermites also turn their view; arm
 * Metodo: entity_set_body_yaw  |  assinatura: fn entity_set_body_yaw(&mut self, entity: EntityRef, yaw: f32) -> Result<bool, LevelWriteError>; /// Side: server. /// Server arm of [`EntityRef::set_pos`]: places the entity at `pos` in place (`Entity.setPos`), without collision, teleport /// packets, dismounting, rotation changes or velocity changes. #[manual_handle] fn entity_set_pos(&mut self, entity: EntityRef, pos: [f64; 3]) -> Result<(), MoveWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityPositionBackendMut extends Host {
    // entity_set_body_yaw fn entity_set_body_yaw(&mut self, entity: EntityRef, yaw: f32) -> Result<bool, LevelWriteError>; /// Side: server. /// Server arm of [`EntityRef::set_pos`]: places the entity at `pos` in place (`Entity.setPos`), without collision, teleport /// packets, dismounting, rotation changes or velocity changes. #[manual_handle] fn entity_set_pos(&mut self, entity: EntityRef, pos: [f64; 3]) -> Result<(), MoveWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}