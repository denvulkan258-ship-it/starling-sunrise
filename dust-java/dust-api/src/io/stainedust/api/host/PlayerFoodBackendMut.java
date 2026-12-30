package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerFoodBackendMut (5 methods).
 */
public interface PlayerFoodBackendMut {
    /** Side: server | Area: player_food | Rust: {@code fn player_feed(&mut self, player: PlayerRef, nutrition: i32, saturation_modifier: f32) -> bool;} */
    Object player_feed(Object... args);

    /** Side: server | Area: player_food | Rust: {@code fn player_add_exhaustion(&mut self, player: PlayerRef, amount: f32) -> bool;} */
    Object player_add_exhaustion(Object... args);

    /** Side: server | Area: player_food | Rust: {@code fn player_set_food_level(&mut self, player: PlayerRef, level: i32) -> bool;} */
    Object player_set_food_level(Object... args);

    /** Side: server | Area: player_food | Rust: {@code fn player_set_saturation(&mut self, player: PlayerRef, saturation: f32) -> bool;} */
    Object player_set_saturation(Object... args);

    /** Side: server | Area: player_food | Rust: {@code fn player_set_exhaustion(&mut self, player: PlayerRef, exhaustion: f32) -> bool;} */
    Object player_set_exhaustion(Object... args);
}
