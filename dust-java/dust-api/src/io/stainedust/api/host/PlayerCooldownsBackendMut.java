package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerCooldownsBackendMut (3 methods).
 */
public interface PlayerCooldownsBackendMut {
    /** Side: server | Area: player_cooldowns | Rust: {@code fn player_set_item_cooldown(&mut self, player: PlayerRef, group: &str, ticks: i32) -> bool;} */
    Object player_set_item_cooldown(Object... args);

    /** Side: server | Area: player_cooldowns | Rust: {@code fn player_remove_item_cooldown(&mut self, player: PlayerRef, group: &str) -> bool;} */
    Object player_remove_item_cooldown(Object... args);

    /** Side: server | Area: player_cooldowns | Rust: {@code fn player_set_warden_warning_cooldown(&mut self, player: PlayerRef, ticks: u32) -> bool;} */
    Object player_set_warden_warning_cooldown(Object... args);
}
