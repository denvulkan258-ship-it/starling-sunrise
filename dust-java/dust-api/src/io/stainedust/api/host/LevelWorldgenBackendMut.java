package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelWorldgenBackendMut (3 methods).
 */
public interface LevelWorldgenBackendMut {
    /** Side: server | Area: level_worldgen | Rust: {@code fn level_place_feature( &mut self, level: LevelRef, feature: &str, pos: [i32; 3], ) -> Result<bool, PlaceFeatureRefusal>;} */
    Object level_place_feature(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_place_placed_feature( &mut self, level: LevelRef, placed_feature: &str, pos: [i32; 3], ) -> Result<bool, PlaceFeatureRefusal>;} */
    Object level_place_placed_feature(Object... args);

    /** Side: both | Area: level_worldgen | Rust: {@code fn level_set_biome(&mut self, level: LevelRef, pos: [i32; 3], biome: &str) -> bool;} */
    Object level_set_biome(Object... args);
}
