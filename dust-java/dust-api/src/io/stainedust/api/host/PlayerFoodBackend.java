package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerFoodBackend (4 methods).
 */
public interface PlayerFoodBackend {
    /** Side: both | Area: player_food | Rust: {@code fn player_needs_food(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_needs_food(Object... args);

    /** Side: both | Area: player_food | Rust: {@code fn player_has_enough_food(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_has_enough_food(Object... args);

    /** Side: both | Area: player_food | Rust: {@code fn player_can_eat(&self, player: PlayerRef, always: bool) -> Option<bool>;} */
    Object player_can_eat(Object... args);

    /** Side: both | Area: player_food | Rust: {@code fn player_food(&self, player: PlayerRef) -> Option<PlayerFood>;} */
    Object player_food(Object... args);
}
