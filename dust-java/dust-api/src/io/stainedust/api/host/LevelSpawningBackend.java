package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelSpawningBackend (4 methods).
 */
public interface LevelSpawningBackend {
    /** Side: server | Area: level_spawning | Rust: {@code fn level_spawn_limits(&self, level: LevelRef) -> Option<SpawnLimits>;} */
    Object level_spawn_limits(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_spawn_flags(&self, level: LevelRef) -> Option<SpawnFlags>;} */
    Object level_spawn_flags(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_can_spawn_entities_in_chunk(&self, level: LevelRef, pos: [i32; 2]) -> Option<bool>;} */
    Object level_can_spawn_entities_in_chunk(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_check_spawn_rules( &self, level: LevelRef, kind: &str, pos: [i32; 3], reason: SpawnReason, light: LightOverride, ) -> Result<bool, LevelReadError>;} */
    Object level_check_spawn_rules(Object... args);
}
