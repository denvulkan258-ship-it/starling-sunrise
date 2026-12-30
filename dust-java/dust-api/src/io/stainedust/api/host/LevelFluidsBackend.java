package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelFluidsBackend (6 methods).
 */
public interface LevelFluidsBackend {
    /** Side: both | Area: level_fluids | Rust: {@code fn level_fluid_flow(&self, level: LevelRef, pos: [i32; 3]) -> Option<Vec3>;} */
    Object level_fluid_flow(Object... args);

    /** Side: server | Area: level_fluids | Rust: {@code fn level_fluid_state(&self, level: LevelRef, pos: [i32; 3]) -> Option<FluidState>;} */
    Object level_fluid_state(Object... args);

    /** Side: both | Area: level_fluids | Rust: {@code fn level_fluid_shape(&self, level: LevelRef, pos: [i32; 3]) -> Option<Vec<[f64; 6]>>; /// Side: server. /// `Fluid.getTickDelay(level)`: the game ticks between a flow step of `fluid` at `pos` and the /// next. Water is 5, lava 30 (10 in the Nether, where it flows fast) and the empty fluid 0; a /// flowing form answers as its source. A mod's world fluid answers what it declared, as its /// `fluid_rules` parts change it at `pos`, floored at 1. None for a stale handle, a client, /// a level parked while the server ticks another, a position that isn't loaded or is outside /// the world, and a fluid with no world form. fn level_fluid_tick_delay( &self, level: LevelRef, fluid: FluidKey, pos: [i32; 3], ) -> Option<i32>;} */
    Object level_fluid_shape(Object... args);

    /** Side: both | Area: level_fluids | Rust: {@code fn level_fluid_height(&self, level: LevelRef, pos: [i32; 3]) -> Option<f32>;} */
    Object level_fluid_height(Object... args);

    /** Side: both | Area: level_fluids | Rust: {@code fn level_fluid_height_for_camera(&self, level: LevelRef, pos: [i32; 3]) -> Option<f32>;} */
    Object level_fluid_height_for_camera(Object... args);

    /** Side: both | Area: level_fluids | Rust: {@code fn level_fluid_can_be_replaced_with( &self, level: LevelRef, pos: [i32; 3], fluid: FluidKey, direction: Direction, ) -> Option<bool>;} */
    Object level_fluid_can_be_replaced_with(Object... args);
}
