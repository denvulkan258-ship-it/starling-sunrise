package io.stainedust.api.host;

/**
 * Sunrise host area interface: MenusClientHost (1 methods).
 */
public interface MenusClientHost {
    /** Side: client | Area: menus | Rust: {@code fn local_player(&self) -> Option<PlayerRef>;} */
    Object local_player(Object... args);
}
