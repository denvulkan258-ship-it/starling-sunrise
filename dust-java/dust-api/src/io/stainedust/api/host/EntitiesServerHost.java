package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntitiesServerHost (4 methods).
 */
public interface EntitiesServerHost {
    /** Side: server | Area: entities | Rust: {@code fn experience_orb(&self, entity: EntityRef) -> Result<Option<ExperienceOrbRef>, LevelReadError>; } /// The handles' reads of the `entities` area, implemented by the game and reached through [`Backend`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait EntitiesBackend { /// Side: server. /// The orb's signed points value (`ExperienceOrb.getValue()`, `DATA_VALUE` int). /// Works across active and parked server levels. Returns /// `Err(LevelReadError::Stale)` for a stale, removed, or held-out orb, and /// `Err(LevelReadError::Unavailable)` on a client or outside the world phase. fn experience_orb_value(&self, orb: ExperienceOrbRef) -> Result<i32, LevelReadError>;} */
    Object experience_orb(Object... args);

    /** Side: server | Area: entities | Rust: {@code fn experience_orb_count(&self, orb: ExperienceOrbRef) -> Result<u32, LevelReadError>;} */
    Object experience_orb_count(Object... args);

    /** Side: server | Area: entities | Rust: {@code fn experience_orb_age(&self, orb: ExperienceOrbRef) -> Result<i32, LevelReadError>;} */
    Object experience_orb_age(Object... args);

    /** Side: both | Area: entities | Rust: {@code fn entity_residency(&self, entity: EntityRef) -> EntityResidency;} */
    Object entity_residency(Object... args);
}
