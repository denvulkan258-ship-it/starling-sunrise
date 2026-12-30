package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerMenusClientBackendMut (1 methods).
 */
public interface PlayerMenusClientBackendMut {
    /** Side: client | Area: player_menus | Rust: {@code fn player_anvil_update( &mut self, player: PlayerRef, pos: [i32; 3], inputs: &mod_api::item::menu::AnvilUpdateInputs<'_>, ) -> Option<mod_api::item::menu::AnvilUpdateEdits>;} */
    Object player_anvil_update(Object... args);
}
