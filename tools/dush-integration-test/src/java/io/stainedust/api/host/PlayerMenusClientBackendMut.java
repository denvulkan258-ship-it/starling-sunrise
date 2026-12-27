package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerMenusClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. The client's implementation of [`PlayerRef::anvil_update`].
 * Metodo: player_anvil_update  |  assinatura: fn player_anvil_update( &mut self, player: PlayerRef, pos: [i32; 3], inputs: &mod_api::item::menu::AnvilUpdateInputs<'_>, ) -> Option<mod_api::item::menu::AnvilUpdateEdits>;
 */
@SideAnnotation(Side.CLIENT)
public interface PlayerMenusClientBackendMut extends Host {
    // player_anvil_update fn player_anvil_update( &mut self, player: PlayerRef, pos: [i32; 3], inputs: &mod_api::item::menu::AnvilUpdateInputs<'_>, ) -> Option<mod_api::item::menu::AnvilUpdateEdits>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}