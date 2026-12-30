package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelDimensionBackend (10 methods).
 */
public interface LevelDimensionBackend {
    /** Side: both | Area: level_dimension | Rust: {@code fn level_logical_height(&self, level: LevelRef) -> Option<i32>;} */
    Object level_logical_height(Object... args);

    /** Side: both | Area: level_dimension | Rust: {@code fn dimension_key_id(&self, key: DimensionKey) -> Option<&str>;} */
    Object dimension_key_id(Object... args);

    /** Side: both | Area: level_dimension | Rust: {@code fn level_height(&self, level: LevelRef) -> Option<(i32, i32)>;} */
    Object level_height(Object... args);

    /** Side: both | Area: level_dimension | Rust: {@code fn level_in_world_bounds(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_in_world_bounds(Object... args);

    /** Side: both | Area: level_dimension | Rust: {@code fn level_in_spawnable_bounds(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_in_spawnable_bounds(Object... args);

    /** Side: both | Area: level_dimension | Rust: {@code fn level_dimension_shape(&self, level: LevelRef) -> Option<LevelDimensionShape>;} */
    Object level_dimension_shape(Object... args);

    /** Side: both | Area: level_dimension | Rust: {@code fn level_dimension_type(&self, level: LevelRef) -> Option<LevelDimensionType<'_>>;} */
    Object level_dimension_type(Object... args);

    /** Side: server | Area: level_dimension | Rust: {@code fn level_sea_level(&self, level: LevelRef) -> Option<i32>;} */
    Object level_sea_level(Object... args);

    /** Side: server | Area: level_dimension | Rust: {@code fn level_is_village(&self, level: LevelRef, pos: [i32; 3]) -> Result<bool, LevelReadError>;} */
    Object level_is_village(Object... args);

    /** Side: server | Area: level_dimension | Rust: {@code fn level_portal_destination( &self, level: LevelRef, portal_pos: [i32; 3], size: [f64; 2], ) -> Result<PortalExit, PortalError>;} */
    Object level_portal_destination(Object... args);
}
