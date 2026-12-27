package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerMenusBackendMut do Sunrise (espelho DUSH).
 * Side: server. Opens a block entity's menu for a connected player (`ServerPlayer.openMenu`). Returns Stale for an invalidated entity; Ok(false) for a wrong-level player, non-provider, cancelled open, a
 * Metodo: player_open_menu  |  assinatura: fn player_open_menu( &mut self, player: PlayerRef, entity: BlockEntityRef, ) -> Result<bool, BlockEntityError>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerMenusBackendMut extends Host {
    // player_open_menu fn player_open_menu( &mut self, player: PlayerRef, entity: BlockEntityRef, ) -> Result<bool, BlockEntityError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}