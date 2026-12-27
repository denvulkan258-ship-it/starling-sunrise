package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerWorldClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Sets the local player's current body yaw in degrees (`LivingEntity.setYBodyRot`). The view, head, previous body angle and packets are unchanged. `Ok(false)` for a stale, nonlocal, or una
 * Metodo: player_set_body_yaw  |  assinatura: fn player_set_body_yaw(&mut self, player: PlayerRef, yaw: f32) -> Result<bool, LevelWriteError>; }
 */
@SideAnnotation(Side.CLIENT)
public interface PlayerWorldClientBackendMut extends Host {
    // player_set_body_yaw fn player_set_body_yaw(&mut self, player: PlayerRef, yaw: f32) -> Result<bool, LevelWriteError>; }
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}