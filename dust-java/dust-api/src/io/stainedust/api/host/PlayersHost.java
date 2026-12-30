package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayersHost (2 methods).
 */
public interface PlayersHost {
    /** Side: both | Area: players | Rust: {@code fn item_cooldown_group(&self, stack: &ItemStack) -> String;} */
    Object item_cooldown_group(Object... args);

    /** Side: both | Area: players | Rust: {@code fn player(&self, uuid: u128) -> Option<PlayerRef>;} */
    Object player(Object... args);
}
