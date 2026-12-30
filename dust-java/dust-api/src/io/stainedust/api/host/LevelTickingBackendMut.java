package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTickingBackendMut (5 methods).
 */
public interface LevelTickingBackendMut {
    /** Side: server | Area: level_ticking | Rust: {@code fn level_block_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_block_tick(Object... args);

    /** Side: server | Area: level_ticking | Rust: {@code fn level_block_random_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_block_random_tick(Object... args);

    /** Side: server | Area: level_ticking | Rust: {@code fn level_schedule_block_tick( &mut self, level: LevelRef, pos: [i32; 3], block: BlockKey, delay: i32, priority: TickPriority, ) -> Result<bool, LevelWriteError>;} */
    Object level_schedule_block_tick(Object... args);

    /** Side: server | Area: level_ticking | Rust: {@code fn level_schedule_fluid_tick( &mut self, level: LevelRef, pos: [i32; 3], fluid: FluidKey, delay: i32, priority: TickPriority, ) -> Result<bool, LevelWriteError>;} */
    Object level_schedule_fluid_tick(Object... args);

    /** Side: server | Area: level_ticking | Rust: {@code fn with_level_random(&mut self, level: LevelRef, draw: RandomDraw<'_>);} */
    Object with_level_random(Object... args);
}
