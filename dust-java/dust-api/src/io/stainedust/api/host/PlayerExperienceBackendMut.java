package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerExperienceBackendMut (7 methods).
 */
public interface PlayerExperienceBackendMut {
    /** Side: server | Area: player_experience | Rust: {@code fn player_set_exp_cooldown(&mut self, player: PlayerRef, ticks: u32) -> bool;} */
    Object player_set_exp_cooldown(Object... args);

    /** Side: server | Area: player_experience | Rust: {@code fn player_set_experience_points(&mut self, player: PlayerRef, points: i32) -> bool;} */
    Object player_set_experience_points(Object... args);

    /** Side: server | Area: player_experience | Rust: {@code fn player_set_experience_levels(&mut self, player: PlayerRef, levels: i32) -> bool;} */
    Object player_set_experience_levels(Object... args);

    /** Side: server | Area: player_experience | Rust: {@code fn player_set_total_experience(&mut self, player: PlayerRef, total: i32) -> bool;} */
    Object player_set_total_experience(Object... args);

    /** Side: server | Area: player_experience | Rust: {@code fn player_give_experience_points(&mut self, player: PlayerRef, points: i32) -> bool;} */
    Object player_give_experience_points(Object... args);

    /** Side: server | Area: player_experience | Rust: {@code fn player_repair_items_with_xp(&mut self, player: PlayerRef, points: i32) -> Option<i32>;} */
    Object player_repair_items_with_xp(Object... args);

    /** Side: server | Area: player_experience | Rust: {@code fn player_give_levels(&mut self, player: PlayerRef, levels: i32) -> bool;} */
    Object player_give_levels(Object... args);
}
