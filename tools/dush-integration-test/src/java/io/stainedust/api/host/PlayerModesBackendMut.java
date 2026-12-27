package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerModesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Stores a server player's `Abilities` and tells their client (`ServerPlayer.onUpdateAbilities`). They stay as written until the player's game mode changes (`GameType.updatePlayerAbilities
 * Metodo: player_set_abilities  |  assinatura: fn player_set_abilities(&mut self, player: PlayerRef, abilities: PlayerAbilities) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerModesBackendMut extends Host {
    // player_set_abilities fn player_set_abilities(&mut self, player: PlayerRef, abilities: PlayerAbilities) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}