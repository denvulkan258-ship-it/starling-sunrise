package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityPhysicsBackendMut (8 methods).
 */
public interface EntityPhysicsBackendMut {
    /** Side: server | Area: entity_physics | Rust: {@code fn entity_reset_fall_distance(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;} */
    Object entity_reset_fall_distance(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_set_delta_movement( &mut self, entity: EntityRef, velocity: [f64; 3], ) -> Result<(), MoveWriteError>;} */
    Object entity_set_delta_movement(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_push(&mut self, entity: EntityRef, delta: [f64; 3]) -> Result<(), MoveWriteError>;} */
    Object entity_push(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_sync_velocity(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;} */
    Object entity_sync_velocity(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_set_collision_exclusions( &mut self, entity: EntityRef, boxes: &[[f64; 6]], ) -> Result<(), CollisionExclusionsError>;} */
    Object entity_set_collision_exclusions(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_set_collider( &mut self, entity: EntityRef, collider: Option<Collider>, ) -> Result<(), ColliderError>;} */
    Object entity_set_collider(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_set_collider_pose( &mut self, entity: EntityRef, pose: ColliderPose, ) -> Result<(), ColliderError>;} */
    Object entity_set_collider_pose(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_set_no_physics(&mut self, entity: EntityRef, no_physics: bool) -> bool;} */
    Object entity_set_no_physics(Object... args);
}
