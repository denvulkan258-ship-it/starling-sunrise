package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityPhysicsClientBackendMut (3 methods).
 */
public interface EntityPhysicsClientBackendMut {
    /** Side: client | Area: entity_physics | Rust: {@code fn entity_reset_fall_distance(&mut self, entity: EntityRef) -> Result<(), MoveWriteError>;} */
    Object entity_reset_fall_distance(Object... args);

    /** Side: client | Area: entity_physics | Rust: {@code fn entity_set_delta_movement( &mut self, entity: EntityRef, velocity: [f64; 3], ) -> Result<(), MoveWriteError>;} */
    Object entity_set_delta_movement(Object... args);

    /** Side: client | Area: entity_physics | Rust: {@code fn entity_push(&mut self, entity: EntityRef, delta: [f64; 3]) -> Result<(), MoveWriteError>;} */
    Object entity_push(Object... args);
}
