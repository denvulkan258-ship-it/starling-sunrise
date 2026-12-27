package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerWorldBackend do Sunrise (espelho DUSH).
 * Side: both. The support block retained from the player's last move (`Entity.mainSupportingBlockPos`), not a new collision query or a read of the current ground flag. `Ok(None)` if no support was retai
 * Metodo: player_supporting_block  |  assinatura: fn player_supporting_block( &self, player: PlayerRef, ) -> Result<Option<BlockPos>, LevelReadError>;
 */
@SideAnnotation(Side.BOTH)
public interface PlayerWorldBackend extends Host {
    // player_supporting_block fn player_supporting_block( &self, player: PlayerRef, ) -> Result<Option<BlockPos>, LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}