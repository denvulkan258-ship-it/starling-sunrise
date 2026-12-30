package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerSleepBackend (3 methods).
 */
public interface PlayerSleepBackend {
    /** Side: server | Area: player_sleep | Rust: {@code fn player_sleep_ignored(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_sleep_ignored(Object... args);

    /** Side: server | Area: player_sleep | Rust: {@code fn player_counts_for_sleep(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_counts_for_sleep(Object... args);

    /** Side: server | Area: player_sleep | Rust: {@code fn player_sleep_timer(&self, player: PlayerRef) -> Option<i32>;} */
    Object player_sleep_timer(Object... args);
}
