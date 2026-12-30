package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerWorldBackend (7 methods).
 */
public interface PlayerWorldBackend {
    /** Side: both | Area: player_world | Rust: {@code fn player_supporting_block( &self, player: PlayerRef, ) -> Result<Option<BlockPos>, LevelReadError>;} */
    Object player_supporting_block(Object... args);

    /** Side: both | Area: player_world | Rust: {@code fn player_on_block(&self, player: PlayerRef) -> Result<Option<BlockPos>, LevelReadError>;} */
    Object player_on_block(Object... args);

    /** Side: both | Area: player_world | Rust: {@code fn player_level(&self, player: PlayerRef) -> Option<LevelRef>;} */
    Object player_level(Object... args);

    /** Side: both | Area: player_world | Rust: {@code fn player_dimension(&self, player: PlayerRef) -> Option<Identifier>;} */
    Object player_dimension(Object... args);

    /** Side: both | Area: player_world | Rust: {@code fn player_collision_flags( &self, player: PlayerRef, ) -> Result<Option<CollisionFlags>, LevelReadError>;} */
    Object player_collision_flags(Object... args);

    /** Side: both | Area: player_world | Rust: {@code fn player_last_death_location(&self, player: PlayerRef) -> Option<GlobalPos>;} */
    Object player_last_death_location(Object... args);

    /** Side: server | Area: player_world | Rust: {@code fn player_respawn_config(&self, player: PlayerRef) -> Option<Option<PlayerRespawnConfig>>;} */
    Object player_respawn_config(Object... args);
}
