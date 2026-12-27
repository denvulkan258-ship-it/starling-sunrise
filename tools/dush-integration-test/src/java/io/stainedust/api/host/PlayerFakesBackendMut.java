package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerFakesBackendMut do Sunrise (espelho DUSH).
 * Side: server. A fake player acts as a player does, through the game's own path for the action (`ServerGamePacketListenerImpl.handleUseItemOn` / `handleUseItem` / `handleInteract`'s ATTACK, and `Server
 * Metodo: player_perform_action  |  assinatura: fn player_perform_action( &mut self, player: PlayerRef, action: PlayerAction, ) -> Result<ActionOutcome, ActionRefused>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerFakesBackendMut extends Host {
    // player_perform_action fn player_perform_action( &mut self, player: PlayerRef, action: PlayerAction, ) -> Result<ActionOutcome, ActionRefused>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}