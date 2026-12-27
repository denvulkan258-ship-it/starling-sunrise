package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerMessagesBackendMut do Sunrise (espelho DUSH).
 * Side: server. A system line in that player's chat, also inside a player's hook for the acting player; false when they aren't on. Refuses text deeper than 512 component nodes before applying any change
 * Metodo: player_tell  |  assinatura: fn player_tell(&mut self, player: PlayerRef, line: Text) -> Result<bool, TextFormError>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerMessagesBackendMut extends Host {
    // player_tell fn player_tell(&mut self, player: PlayerRef, line: Text) -> Result<bool, TextFormError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}