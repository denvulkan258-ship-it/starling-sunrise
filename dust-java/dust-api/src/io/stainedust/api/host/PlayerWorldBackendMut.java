package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerWorldBackendMut (6 methods).
 */
public interface PlayerWorldBackendMut {
    /** Side: server | Area: player_world | Rust: {@code fn player_set_respawn_config( &mut self, player: PlayerRef, config: Option<PlayerRespawnConfig>, ) -> bool;} */
    Object player_set_respawn_config(Object... args);

    /** Side: server | Area: player_world | Rust: {@code fn player_set_last_death_location( &mut self, player: PlayerRef, location: Option<GlobalPos>, ) -> bool;} */
    Object player_set_last_death_location(Object... args);

    /** Side: server | Area: player_world | Rust: {@code fn player_set_chunk_areas( &mut self, player: PlayerRef, areas: &[ChunkArea], ) -> Result<(), ChunkAreaRefusal>;} */
    Object player_set_chunk_areas(Object... args);

    /** Side: both | Area: player_world | Rust: {@code fn player_simulate_move( &mut self, player: PlayerRef, input: PlayerInput, ) -> Option<SimulatedMove>;} */
    Object player_simulate_move(Object... args);

    /** Side: server | Area: player_world | Rust: {@code fn player_respawn(&mut self, player: PlayerRef) -> Result<(), RespawnRefusal>;} */
    Object player_respawn(Object... args);

    /** Side: server | Area: player_world | Rust: {@code fn player_respawn_target( &mut self, player: PlayerRef, ) -> Result<RespawnTarget, RespawnTargetUnavailable>;} */
    Object player_respawn_target(Object... args);
}
