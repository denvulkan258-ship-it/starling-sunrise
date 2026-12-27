package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerProgressBackendMut do Sunrise (espelho DUSH).
 * Side: server. Awards an advancement or one of its criteria to `player`, mirroring `PlayerAdvancements.award(holder, criterion)` (and `AdvancementCommands.Action.GRANT` when `criterion` is `None`). Wit
 * Metodo: player_award_advancement  |  assinatura: fn player_award_advancement( &mut self, player: PlayerRef, id: &Identifier, criterion: Option<&str>, ) -> Result<bool, AdvancementError>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerProgressBackendMut extends Host {
    // player_award_advancement fn player_award_advancement( &mut self, player: PlayerRef, id: &Identifier, criterion: Option<&str>, ) -> Result<bool, AdvancementError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}