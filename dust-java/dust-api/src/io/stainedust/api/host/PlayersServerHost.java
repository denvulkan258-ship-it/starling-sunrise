package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayersServerHost (3 methods).
 */
public interface PlayersServerHost {
    /** Side: server | Area: players | Rust: {@code fn fake_player(&mut self, level: LevelRef, uuid: u128, name: &str) -> Option<PlayerRef>;} */
    Object fake_player(Object... args);

    /** Side: server | Area: players | Rust: {@code fn server_max_players(&self) -> Option<u32>;} */
    Object server_max_players(Object... args);

    /** Side: server | Area: players | Rust: {@code fn server_set_max_players(&mut self, max_players: u32) -> Result<(), PlayerLimitRefusal>;} */
    Object server_set_max_players(Object... args);
}
