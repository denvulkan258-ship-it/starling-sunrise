package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityPositionBackendMut (9 methods).
 */
public interface EntityPositionBackendMut {
    /** Side: server | Area: entity_position | Rust: {@code fn entity_set_body_yaw(&mut self, entity: EntityRef, yaw: f32) -> Result<bool, LevelWriteError>; /// Side: server. /// Server arm of [`EntityRef::set_pos`]: places the entity at `pos` in place (`Entity.setPos`), without collision, teleport /// packets, dismounting, rotation changes or velocity changes. #[manual_handle] fn entity_set_pos(&mut self, entity: EntityRef, pos: [f64; 3]) -> Result<(), MoveWriteError>;} */
    Object entity_set_body_yaw(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_set_on_ground( &mut self, entity: EntityRef, on_ground: bool, ) -> Result<(), MoveWriteError>;} */
    Object entity_set_on_ground(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_teleport_to( &mut self, entity: EntityRef, pos: [f64; 3], rotation: Option<[f32; 2]>, ) -> bool;} */
    Object entity_teleport_to(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_move_by( &mut self, entity: EntityRef, delta: [f64; 3], cause: MoveCause, ) -> Result<[f64; 3], MoveWriteError>; /// Side: server. /// Sends the entity to `pos` in the level `dimension` (`minecraft:the_nether`, /// or a level a mod registered), as `Entity.teleport` does with a portal's /// transition: `pos` is in that level's own coordinates (nothing scales it /// by `coordinate_scale`), a level nobody has entered opens first, and the /// entity keeps its motion as it is, unturned (`Relative.DELTA`; a /// minecart's is clamped to 0.4 along x and z, its `getKnownMovement`). A /// mod that wants it stopped or turned sets its velocity first /// (`EntityRef::set_delta_movement`). It takes a player, a mob, a boat, a minecart (a /// vehicle takes its passengers along), an item, a primed TNT, an experience /// orb, an arrow, a trident, a firework and the thrown items and fireballs a /// chunk saves. Into another level anything but a player is recreated there /// with its stack, owner, thrower and portal cooldown, under a new handle: /// the old one is stale. That move is a change of level, not a section /// crossing: the section-crossing report (`entity_entering_section`) does not /// tell it, the entity's later moves there are told as any entity's, and this /// call adds no report of its own. A player arrives after the current tick, /// still (its client holds its motion), and `player_teleported` and /// `player_changed_dimension` report the move. `player_changed_dimension` /// (NeoForge's `PlayerChangedDimensionEvent`) is the point after which the /// player is in the target level, that level in place and the player's state /// in it: a mod's "entered" and "left" go by that hook, not by this call's /// return, when the player is still in the level it left. In the entity's own level it /// moves as `entity_teleport_to` does, keeping its motion. False for a stale /// handle, what `entity_teleport_to` refuses, a dimension that isn't /// registered, a primed TNT a mob rides, and the kinds it cannot move into /// another level (armor stands, falling blocks, ender pearls, wind charges, /// entities Sunrise doesn't simulate). A fake player stays where it is, and /// so does an entity whose travel a mod cancels (`entity_travel_to_dimension`);} */
    Object entity_move_by(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_teleport_to_level( &mut self, entity: EntityRef, dimension: &str, pos: [f64; 3], rotation: Option<[f32; 2]>, ) -> bool;} */
    Object entity_teleport_to_level(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_set_rotation(&mut self, entity: EntityRef, yaw: f32, pitch: f32) -> bool;} */
    Object entity_set_rotation(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_set_head_yaw(&mut self, entity: EntityRef, yaw: f32) -> bool;} */
    Object entity_set_head_yaw(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_set_hanging_direction(&mut self, entity: EntityRef, direction: Direction) -> bool;} */
    Object entity_set_hanging_direction(Object... args);

    /** Side: server | Area: entity_position | Rust: {@code fn entity_set_item_frame_rotation(&mut self, entity: EntityRef, rotation: u8) -> bool;} */
    Object entity_set_item_frame_rotation(Object... args);
}
