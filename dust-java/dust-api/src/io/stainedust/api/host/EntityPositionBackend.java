package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityPositionBackend (7 methods).
 */
public interface EntityPositionBackend {
    /** Side: both | Area: entity_position | Rust: {@code fn entity_position(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: both. /// The block the entity's position is in (`Entity.blockPosition`), derived /// from `entity_position`: on a client, answers for the local player and /// tracked entities (including displays). API 373. fn entity_block_position(&self, entity: EntityRef) -> Option<[i32; 3]>; /// Side: both. /// The entity's yaw and pitch in degrees (`Entity.getYRot`, `getXRot`); 0 /// for the kinds that don't turn. API 373. fn entity_rotation(&self, entity: EntityRef) -> Option<[f32; 2]>; /// Side: both. /// Where the entity was when its current tick began (`Entity.xo`, `yo`, `zo`): what /// `Entity.setOldPosAndRot` stored in `Entity.commonTick`, which the level's entity pass /// (`ServerLevel.tickNonPassenger`, `ClientLevel.tickNonPassenger`, and `tickPassenger` for /// a rider) runs before the entity's own tick, and a teleport or a load also sets. Between /// two ticks it is the position the last tick started from, so a move this tick made goes /// from here to [`EntityRef::position`]; [`EntityRef::position_at`] eases between them as /// `Entity.getPosition(float)` does. NeoForge mods read the same vanilla fields. /// /// A server's player is snapped wherever the server moves it (`absSnapTo` for an accepted /// move and after `ServerGamePacketListenerImpl.tickPlayer`), so it reads its position. /// On a client, the local player's own (where the camera eases from), and the client's /// copy of every entity it ticks; an entity the client tracks without a body of its own /// answers from the copy [`EntityRef::position`] reads. None for a stale handle or an /// entity whose body the client doesn't keep. fn entity_previous_position(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: both. /// The yaw and pitch in degrees when the entity's current tick began (`Entity.yRotO`, /// `xRotO`), in the order of [`EntityRef::rotation`]: what `Entity.setOldPosAndRot` stored, /// as for [`EntityRef::previous_position`]. `Entity.turn` moves them with the view, and a /// projectile's `ProjectileUtil.rotateTowardsMovement` and `ProjectileDeflection.REVERSE` /// shift them, as vanilla does. A renderer eases from here to the rotation /// (`Entity.getViewYRot(float)`, `getViewXRot(float)`). NeoForge mods read the same vanilla /// fields. On a client, the local player's and those of every entity the client keeps a /// body for, as [`EntityRef::rotation`] answers. None for a stale handle or an entity /// whose body the client doesn't keep. fn entity_previous_rotation(&self, entity: EntityRef) -> Option<[f32; 2]>; /// Side: both. /// Whether the entity stands on a block (`Entity.onGround`). API 379. /// On a client, the local player's own predicted flag (the one it sends); for another /// kept entity, including a tracked player, its client copy's flag. Neither is server /// authority. None for a stale handle or an entity whose body the client doesn't keep. fn entity_on_ground(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_position(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_horizontal_collision(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_horizontal_collision(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_vertical_collision(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_vertical_collision(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_on_block(&self, entity: EntityRef) -> Option<[i32; 3]>; /// Side: server. /// The square of the distance from the entity's feet to `pos` /// (`Entity.distanceToSqr`). API 379. fn entity_distance_to_sqr(&self, entity: EntityRef, pos: [f64; 3]) -> Option<f64>;} */
    Object entity_on_block(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_head_yaw(&self, entity: EntityRef) -> Option<f32>;} */
    Object entity_head_yaw(Object... args);

    /** Side: both | Area: entity_position | Rust: {@code fn entity_body_yaw(&self, entity: EntityRef) -> Option<f32>;} */
    Object entity_body_yaw(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_direction(&self, entity: EntityRef) -> Option<&'static str>;} */
    Object entity_direction(Object... args);
}
