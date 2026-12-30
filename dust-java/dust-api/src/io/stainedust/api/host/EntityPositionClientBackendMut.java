package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityPositionClientBackendMut (3 methods).
 */
public interface EntityPositionClientBackendMut {
    /** Side: client | Area: entity_position | Rust: {@code fn entity_set_pos(&mut self, entity: EntityRef, pos: [f64; 3]) -> Result<(), MoveWriteError>;} */
    Object entity_set_pos(Object... args);

    /** Side: client | Area: entity_position | Rust: {@code fn entity_set_on_ground( &mut self, entity: EntityRef, on_ground: bool, ) -> Result<(), MoveWriteError>;} */
    Object entity_set_on_ground(Object... args);

    /** Side: client | Area: entity_position | Rust: {@code fn entity_move_by( &mut self, entity: EntityRef, delta: [f64; 3], cause: MoveCause, ) -> Result<[f64; 3], MoveWriteError>; /// Side: client. /// Moves or interpolates an observed remote entity to `position` (and /// optional `[yaw, pitch]` rotation in degrees), as vanilla's /// `Entity.moveOrInterpolateTo` does: routes to the entity family's own /// interpolation handler (its own step count), and falls back to setting /// the position and rotation directly for families without a handler (as /// vanilla's `InterpolationHandler.NO_OP` does). /// /// This updates client display state for bodies the server owns; the next /// server update wins. Returns `false` and changes nothing for a body the /// client simulates (the local player, a vehicle the local player is /// driving, or a `SERVER_AND_CLIENT` body such as an item, primed TNT, /// falling block, projectile, experience orb or dying dragon), for any /// non-finite coordinate or angle, for a stale or untracked handle, or /// outside a client world. fn entity_interpolate_to( &mut self, entity: EntityRef, position: [f64; 3], rotation: Option<[f32; 2]>, ) -> bool;} */
    Object entity_move_by(Object... args);
}
