package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntitySightBackend (2 methods).
 */
public interface EntitySightBackend {
    /** Side: both | Area: entity_sight | Rust: {@code fn entity_eye_height(&self, entity: EntityRef) -> Option<f64>;} */
    Object entity_eye_height(Object... args);

    /** Side: both | Area: entity_sight | Rust: {@code fn entity_eye_position(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: server. /// The unit vector the entity looks along (`Entity.getViewVector`, from /// its pitch and yaw). API 379. fn entity_view_vector(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: both. /// The unit vector that points up out of the entity's head /// (`Entity.getUpVector`): its view vector turned a quarter of a turn /// toward the zenith, so a level look gives straight up and a look down /// leans it forward. From the entity's pitch and yaw. fn entity_up_vector(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: server. /// A ray from the entity's eyes along its view vector, `distance` blocks /// long, against block outlines with an empty collision context and either /// `ClipFluid::Any` (`include_fluids = true`) or `ClipFluid::None` (`false`), /// matching `Entity.pick(distance, 1.0F, includeFluids)`. `distance` is signed /// and must be finite. A miss is the hit with `miss` set. This clips blocks /// and fluids only; for entities, use [`LevelRef::ray_trace_nearest_entity`] /// or [`LevelRef::ray_trace_entities`]. Returns `None` for a stale handle, /// a non-finite `distance`, or when `LevelRef::clip` returns an error or /// `ClipOutcome::Unloaded`. fn entity_pick( &self, entity: EntityRef, distance: f64, include_fluids: bool, ) -> Option<ClipHit>;} */
    Object entity_eye_position(Object... args);
}
