package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerWorldBackendMut do Sunrise (espelho DUSH).
 * Side: server. `ServerPlayer.setRespawnPosition`, as `/spawnpoint` sets it: the player's respawn point becomes `config`, or is forgotten for None (they then respawn at the world spawn). The yaw wraps t
 * Metodo: player_set_respawn_config  |  assinatura: fn player_set_respawn_config( &mut self, player: PlayerRef, config: Option<PlayerRespawnConfig>, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerWorldBackendMut extends Host {
    // player_set_respawn_config fn player_set_respawn_config( &mut self, player: PlayerRef, config: Option<PlayerRespawnConfig>, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}