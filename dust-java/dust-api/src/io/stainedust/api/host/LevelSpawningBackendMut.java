package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelSpawningBackendMut (6 methods).
 */
public interface LevelSpawningBackendMut {
    /** Side: server | Area: level_spawning | Rust: {@code fn level_spawn_mob( &mut self, level: LevelRef, kind: &str, pos: [f64; 3], reason: SpawnReason, ) -> Option<EntityRef>;} */
    Object level_spawn_mob(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_spawn_entity( &mut self, level: LevelRef, kind: &str, pos: [f64; 3], spawn: &EntitySpawn, ) -> Option<EntityRef>;} */
    Object level_spawn_entity(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_spawn_falling_block( &mut self, level: LevelRef, state: BlockState, pos: [f64; 3], velocity: [f64; 3], falling: Falling, ) -> Result<Option<EntityRef>, LevelWriteError>;} */
    Object level_spawn_falling_block(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_set_spawn_limits(&mut self, level: LevelRef, limits: SpawnLimits) -> bool;} */
    Object level_set_spawn_limits(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_set_spawn_flags(&mut self, level: LevelRef, flags: SpawnFlags) -> bool;} */
    Object level_set_spawn_flags(Object... args);

    /** Side: server | Area: level_spawning | Rust: {@code fn level_summon( &mut self, level: LevelRef, kind: &str, pos: [f64; 3], nbt: Compound, ) -> Result<Option<EntityRef>, LevelWriteError>;} */
    Object level_summon(Object... args);
}
