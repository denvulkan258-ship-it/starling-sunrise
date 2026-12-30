package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityPhysicsBackend (5 methods).
 */
public interface EntityPhysicsBackend {
    /** Side: both | Area: entity_physics | Rust: {@code fn entity_delta_movement(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: server. /// The server's accumulated `Entity.fallDistance`, in blocks. For a player this is /// the distance tracked from accepted moves. Zero for a kind that does not keep a fall /// distance; None when the handle is stale or its body is unavailable. fn entity_fall_distance(&self, entity: EntityRef) -> Option<f64>;} */
    Object entity_delta_movement(Object... args);

    /** Side: both | Area: entity_physics | Rust: {@code fn entity_piston_push_reaction( &self, entity: EntityRef, ) -> Result<Option<PushReaction>, LevelReadError>;} */
    Object entity_piston_push_reaction(Object... args);

    /** Side: both | Area: entity_physics | Rust: {@code fn entity_is_hanging(&self, entity: EntityRef) -> Result<Option<bool>, LevelReadError>;} */
    Object entity_is_hanging(Object... args);

    /** Side: both | Area: entity_physics | Rust: {@code fn entity_bounding_box(&self, entity: EntityRef) -> Option<[[f64; 3]; 2]>; /// Side: server. /// The entity's width and height (`Entity.getBbWidth`, `getBbHeight`): /// its box's, so a baby's or a scaled entity's own. fn entity_dimensions(&self, entity: EntityRef) -> Option<[f64; 2]>; /// Side: server. /// `Entity.noPhysics`: a player's is whether it spectates (`Player.tick` /// sets it from `isSpectator`); a mob's or a general entity row's is false until written (a /// vex sets it only for /// the length of its own tick); an arrow's or a trident's is its /// `AbstractArrow.noPhysics`, set once a loyal trident turns back. The /// ender dragon, an area-effect cloud, an ominous item spawner and a /// shulker bullet set it in their constructors and never clear it. fn entity_no_physics(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_bounding_box(Object... args);

    /** Side: server | Area: entity_physics | Rust: {@code fn entity_collider(&self, entity: EntityRef) -> Option<Collider>;} */
    Object entity_collider(Object... args);
}
