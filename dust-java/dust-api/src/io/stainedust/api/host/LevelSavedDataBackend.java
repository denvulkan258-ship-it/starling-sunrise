package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelSavedDataBackend (5 methods).
 */
public interface LevelSavedDataBackend {
    /** Side: server | Area: level_saved_data | Rust: {@code fn level_raid(&self, level: LevelRef, id: i32) -> Option<RaidRef>;} */
    Object level_raid(Object... args);

    /** Side: server | Area: level_saved_data | Rust: {@code fn level_raid_at(&self, level: LevelRef, pos: [i32; 3]) -> Option<RaidRef>;} */
    Object level_raid_at(Object... args);

    /** Side: server | Area: level_saved_data | Rust: {@code fn level_visit_raids( &self, level: LevelRef, visit: &mut dyn FnMut(RaidRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_raids(Object... args);

    /** Side: server | Area: level_saved_data | Rust: {@code fn level_respawn_data(&self, level: LevelRef) -> Option<RespawnData>;} */
    Object level_respawn_data(Object... args);

    /** Side: server | Area: level_saved_data | Rust: {@code fn level_visit_map_data( &self, level: LevelRef, id: i32, visit: &mut dyn FnMut(MapState<'_>), ) -> Result<Option<()>, LevelReadError>;} */
    Object level_visit_map_data(Object... args);
}
