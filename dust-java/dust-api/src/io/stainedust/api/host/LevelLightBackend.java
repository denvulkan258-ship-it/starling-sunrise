package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelLightBackend (4 methods).
 */
public interface LevelLightBackend {
    /** Side: both | Area: level_light | Rust: {@code fn level_get_sky_darken(&self, level: LevelRef) -> Option<i32>;} */
    Object level_get_sky_darken(Object... args);

    /** Side: both | Area: level_light | Rust: {@code fn level_brightness(&self, level: LevelRef, layer: LightLayer, pos: [i32; 3]) -> Option<i32>;} */
    Object level_brightness(Object... args);

    /** Side: both | Area: level_light | Rust: {@code fn level_get_light_emission( &self, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> Result<u8, LevelReadError>;} */
    Object level_get_light_emission(Object... args);

    /** Side: both | Area: level_light | Rust: {@code fn level_can_see_sky(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_can_see_sky(Object... args);
}
