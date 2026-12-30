package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerMenusBackendMut (6 methods).
 */
public interface PlayerMenusBackendMut {
    /** Side: server | Area: player_menus | Rust: {@code fn player_open_menu( &mut self, player: PlayerRef, entity: BlockEntityRef, ) -> Result<bool, BlockEntityError>;} */
    Object player_open_menu(Object... args);

    /** Side: server | Area: player_menus | Rust: {@code fn player_open_chest_menu( &mut self, player: PlayerRef, rows: u8, title: Text, items: Vec<Option<ItemStack>>, replace: MenuReplace, ) -> Result<MenuRef, OpenMenuError>;} */
    Object player_open_chest_menu(Object... args);

    /** Side: server | Area: player_menus | Rust: {@code fn player_open_mod_menu( &mut self, player: PlayerRef, request: ModMenuOpen, ) -> Result<Option<MenuRef>, OpenMenuError>;} */
    Object player_open_mod_menu(Object... args);

    /** Side: server | Area: player_menus | Rust: {@code fn player_next_container_counter(&mut self, player: PlayerRef) -> Option<i32>;} */
    Object player_next_container_counter(Object... args);

    /** Side: server | Area: player_menus | Rust: {@code fn player_open_ender_chest( &mut self, player: PlayerRef, title: Text, ) -> Result<bool, OpenMenuError>;} */
    Object player_open_ender_chest(Object... args);

    /** Side: server | Area: player_menus | Rust: {@code fn player_anvil_update( &mut self, player: PlayerRef, pos: [i32; 3], inputs: &mod_api::item::menu::AnvilUpdateInputs<'_>, ) -> Option<mod_api::item::menu::AnvilUpdateEdits>;} */
    Object player_anvil_update(Object... args);
}
