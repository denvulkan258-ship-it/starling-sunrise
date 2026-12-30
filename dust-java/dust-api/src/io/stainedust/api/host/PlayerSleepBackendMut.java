package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerSleepBackendMut (2 methods).
 */
public interface PlayerSleepBackendMut {
    /** Side: server | Area: player_sleep | Rust: {@code fn player_set_sleep_ignored(&mut self, player: PlayerRef, ignored: bool) -> bool;} */
    Object player_set_sleep_ignored(Object... args);

    /** Side: server | Area: player_sleep | Rust: {@code fn player_set_sleep_timer(&mut self, player: PlayerRef, ticks: i32) -> bool;} */
    Object player_set_sleep_timer(Object... args);
}
