package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerMenusBackend (2 methods).
 */
public interface PlayerMenusBackend {
    /** Side: both | Area: player_menus | Rust: {@code fn player_container_menu(&self, player: PlayerRef) -> Option<MenuRef>;} */
    Object player_container_menu(Object... args);

    /** Side: server | Area: player_menus | Rust: {@code fn player_container_counter(&self, player: PlayerRef) -> Option<i32>;} */
    Object player_container_counter(Object... args);
}
