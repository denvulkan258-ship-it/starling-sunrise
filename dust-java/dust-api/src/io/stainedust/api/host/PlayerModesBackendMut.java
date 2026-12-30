package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerModesBackendMut (2 methods).
 */
public interface PlayerModesBackendMut {
    /** Side: server | Area: player_modes | Rust: {@code fn player_set_abilities(&mut self, player: PlayerRef, abilities: PlayerAbilities) -> bool;} */
    Object player_set_abilities(Object... args);

    /** Side: server | Area: player_modes | Rust: {@code fn player_set_game_mode(&mut self, player: PlayerRef, mode: GameMode) -> bool;} */
    Object player_set_game_mode(Object... args);
}
