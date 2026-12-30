package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerCooldownsBackend (3 methods).
 */
public interface PlayerCooldownsBackend {
    /** Side: server | Area: player_cooldowns | Rust: {@code fn player_item_cooldowns(&self, player: PlayerRef) -> Option<Vec<ItemCooldown>>;} */
    Object player_item_cooldowns(Object... args);

    /** Side: both | Area: player_cooldowns | Rust: {@code fn player_has_item_cooldown(&self, player: PlayerRef, group: &str) -> Option<bool>;} */
    Object player_has_item_cooldown(Object... args);

    /** Side: server | Area: player_cooldowns | Rust: {@code fn player_item_cooldown_percent(&self, player: PlayerRef, group: &str) -> Option<f32>;} */
    Object player_item_cooldown_percent(Object... args);
}
