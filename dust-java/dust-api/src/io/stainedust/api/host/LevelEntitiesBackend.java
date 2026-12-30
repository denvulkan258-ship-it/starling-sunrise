package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelEntitiesBackend (7 methods).
 */
public interface LevelEntitiesBackend {
    /** Side: server | Area: level_entities | Rust: {@code fn level_entity_by_uuid(&self, level: LevelRef, uuid: EntityUuid) -> Option<EntityRef>;} */
    Object level_entity_by_uuid(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_visit_all_entities( &self, level: LevelRef, visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_all_entities(Object... args);

    /** Side: both | Area: level_entities | Rust: {@code fn level_visit_entities_in( &self, level: LevelRef, min: [f64; 3], max: [f64; 3], visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_entities_in(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_visit_online_players( &self, level: LevelRef, visit: &mut dyn FnMut(PlayerRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_online_players(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_visit_experience_orbs( &self, level: LevelRef, min: [f64; 3], max: [f64; 3], visit: &mut dyn FnMut(ExperienceOrbRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_experience_orbs(Object... args);

    /** Side: server | Area: level_entities | Rust: {@code fn level_ray_trace_entities( &self, level: LevelRef, from: [f64; 3], to: [f64; 3], margin: f64, exclude: Option<EntityRef>, ) -> Option<Vec<EntityRayHit>>;} */
    Object level_ray_trace_entities(Object... args);

    /** Side: both | Area: level_entities | Rust: {@code fn level_ray_trace_nearest_entity( &self, level: LevelRef, from: [f64; 3], to: [f64; 3], margin: f64, exclude: Option<EntityRef>, accept: &mut dyn FnMut(EntityRef) -> bool, ) -> Result<Option<EntityRayHit>, LevelReadError>;} */
    Object level_ray_trace_nearest_entity(Object... args);
}
