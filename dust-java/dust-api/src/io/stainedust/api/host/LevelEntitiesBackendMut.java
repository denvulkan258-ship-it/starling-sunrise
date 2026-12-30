package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelEntitiesBackendMut (5 methods).
 */
public interface LevelEntitiesBackendMut {
    /** Side: server | Area: level_entities | Rust: {@code fn level_pop_resource( &mut self, level: LevelRef, pos: [i32; 3], stack: ItemStack, ) -> Result<Option<EntityRef>, StackWriteError>;} */
    Object level_pop_resource(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_spawn_item( &mut self, level: LevelRef, x: f64, y: f64, z: f64, stack: ItemStack, pickup_delay: i32, ) -> Result<Option<EntityRef>, StackWriteError>;} */
    Object level_spawn_item(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_spawn_item_with_motion( &mut self, level: LevelRef, x: f64, y: f64, z: f64, stack: ItemStack, motion: [f64; 3], pickup_delay: i32, ) -> Result<Option<EntityRef>, StackWriteError>;} */
    Object level_spawn_item_with_motion(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_award_experience( &mut self, level: LevelRef, x: f64, y: f64, z: f64, amount: u32, ) -> bool;} */
    Object level_award_experience(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_visit_entities_in_parked( &mut self, level: LevelRef, min: [f64; 3], max: [f64; 3], visit: &mut dyn FnMut(EntityRef, [f64; 3]) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_entities_in_parked(Object... args);
}
