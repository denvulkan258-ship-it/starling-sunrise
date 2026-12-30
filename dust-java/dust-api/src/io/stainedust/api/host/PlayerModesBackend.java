package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerModesBackend (10 methods).
 */
public interface PlayerModesBackend {
    /** Side: server | Area: player_modes | Rust: {@code fn player_has_infinite_materials(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_has_infinite_materials(Object... args);

    /** Side: server | Area: player_modes | Rust: {@code fn player_can_use_game_master_blocks(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_can_use_game_master_blocks(Object... args);

    /** Side: server | Area: player_modes | Rust: {@code fn player_previous_game_mode(&self, player: PlayerRef) -> Option<Option<GameMode>>;} */
    Object player_previous_game_mode(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_is_secondary_use_active(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_is_secondary_use_active(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_game_mode(&self, player: PlayerRef) -> Option<GameMode>;} */
    Object player_game_mode(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_is_creative(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_is_creative(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_is_spectator(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_is_spectator(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_may_build(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_may_build(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_abilities(&self, player: PlayerRef) -> Option<PlayerAbilities>;} */
    Object player_abilities(Object... args);

    /** Side: both | Area: player_modes | Rust: {@code fn player_may_fly(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_may_fly(Object... args);
}
