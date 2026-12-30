package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerExperienceBackend (3 methods).
 */
public interface PlayerExperienceBackend {
    /** Side: server | Area: player_experience | Rust: {@code fn player_exp_cooldown(&self, player: PlayerRef) -> Option<u32>;} */
    Object player_exp_cooldown(Object... args);

    /** Side: both | Area: player_experience | Rust: {@code fn player_experience(&self, player: PlayerRef) -> Option<PlayerExperience>;} */
    Object player_experience(Object... args);

    /** Side: both | Area: player_experience | Rust: {@code fn player_xp_needed_for_next_level(&self, player: PlayerRef) -> Option<i32>;} */
    Object player_xp_needed_for_next_level(Object... args);
}
