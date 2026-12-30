package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntitiesBackendMut (3 methods).
 */
public interface EntitiesBackendMut {
    /** Side: server | Area: entities | Rust: {@code fn experience_orb_set_value( &mut self, orb: ExperienceOrbRef, value: i32, ) -> Result<(), ExperienceOrbWriteError>;} */
    Object experience_orb_set_value(Object... args);

    /** Side: server | Area: entities | Rust: {@code fn experience_orb_set_count( &mut self, orb: ExperienceOrbRef, count: u32, ) -> Result<(), ExperienceOrbWriteError>;} */
    Object experience_orb_set_count(Object... args);

    /** Side: server | Area: entities | Rust: {@code fn experience_orb_set_age( &mut self, orb: ExperienceOrbRef, age: i32, ) -> Result<(), ExperienceOrbWriteError>;} */
    Object experience_orb_set_age(Object... args);
}
