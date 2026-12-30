package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelCollisionBackend (10 methods).
 */
public interface LevelCollisionBackend {
    /** Side: both | Area: level_collision | Rust: {@code fn level_visit_block_collision( &self, level: LevelRef, pos: [i32; 3], visit: &mut dyn FnMut([f64; 6]) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_block_collision(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_block_floor_height(&self, level: LevelRef, pos: [i32; 3]) -> Option<f64>;} */
    Object level_block_floor_height(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_visit_block_shape( &self, level: LevelRef, state: BlockState, pos: [i32; 3], kind: BlockShapeKind, visit: &mut dyn FnMut([f64; 6]) -> core::ops::ControlFlow<()>, ) -> Option<core::ops::ControlFlow<()>>;} */
    Object level_visit_block_shape(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_state_is_suffocating( &self, level: LevelRef, state: BlockState, pos: [i32; 3], ) -> Option<bool>;} */
    Object level_state_is_suffocating(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_clip( &self, level: LevelRef, from: [f64; 3], to: [f64; 3], blocks: ClipBlock, fluids: ClipFluid, context: CollisionContext, ) -> Result<ClipOutcome, ClipError>;} */
    Object level_clip(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_block_face_sturdy( &self, level: LevelRef, pos: [i32; 3], face: BlockFace, support: SupportType, ) -> Option<bool>;} */
    Object level_block_face_sturdy(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_visit_block_collisions( &self, level: LevelRef, aabb: [f64; 6], visit: &mut dyn FnMut(&VoxelShape) -> std::ops::ControlFlow<()>, ) -> Option<std::ops::ControlFlow<()>>;} */
    Object level_visit_block_collisions(Object... args);

    /** Side: server | Area: level_collision | Rust: {@code fn level_line_of_sight(&self, level: LevelRef, from: [f64; 3], to: [f64; 3]) -> Option<bool>;} */
    Object level_line_of_sight(Object... args);

    /** Side: both | Area: level_collision | Rust: {@code fn level_has_collisions(&self, level: LevelRef, aabb: [f64; 6]) -> Option<bool>;} */
    Object level_has_collisions(Object... args);

    /** Side: server | Area: level_collision | Rust: {@code fn level_is_unobstructed( &self, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> Result<bool, LevelReadError>;} */
    Object level_is_unobstructed(Object... args);
}
