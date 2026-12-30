package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityAirFluidsBackend (7 methods).
 */
public interface EntityAirFluidsBackend {
    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_visit_fluid_heights( &self, entity: EntityRef, visit: &mut dyn for<'a> FnMut(&'a str, f64) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object entity_visit_fluid_heights(Object... args);

    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_eye_fluid(&self, entity: EntityRef) -> Option<Option<&'static str>>;} */
    Object entity_eye_fluid(Object... args);

    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_is_in_water(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_in_water(Object... args);

    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_is_in_lava(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_in_lava(Object... args);

    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_is_under_water(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_under_water(Object... args);

    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_air_supply(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_air_supply(Object... args);

    /** Side: both | Area: entity_air_fluids | Rust: {@code fn entity_max_air_supply(&self, entity: EntityRef) -> Option<i32>;} */
    Object entity_max_air_supply(Object... args);
}
