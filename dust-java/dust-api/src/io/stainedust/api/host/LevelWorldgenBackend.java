package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelWorldgenBackend (12 methods).
 */
public interface LevelWorldgenBackend {
    /** Side: server | Area: level_worldgen | Rust: {@code fn level_find_closest_biome( &self, level: LevelRef, biome: &str, parameters: BiomeSearch, ) -> Option<BiomeSearchResult>;} */
    Object level_find_closest_biome(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_find_nearest_structure( &self, level: LevelRef, structure: &str, parameters: StructureSearch, ) -> Option<StructureSearchResult>;} */
    Object level_find_nearest_structure(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_structures_with_piece_at( &self, level: LevelRef, pos: [i32; 3], structure: &str, ) -> Option<Vec<String>>;} */
    Object level_structures_with_piece_at(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_structures_at( &self, level: LevelRef, pos: [i32; 3], structure: &str, ) -> Option<Vec<String>>;} */
    Object level_structures_at(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_biome_at(&self, level: LevelRef, pos: [i32; 3]) -> Option<String>;} */
    Object level_biome_at(Object... args);

    /** Side: client | Area: level_worldgen | Rust: {@code fn level_client_biome(&self, level: LevelRef, pos: [i32; 3]) -> Option<String>;} */
    Object level_client_biome(Object... args);

    /** Side: both | Area: level_worldgen | Rust: {@code fn level_biome_spawners(&self, level: LevelRef, biome: &str) -> Option<Vec<BiomeSpawners>>;} */
    Object level_biome_spawners(Object... args);

    /** Side: both | Area: level_worldgen | Rust: {@code fn level_biome_effects(&self, level: LevelRef, biome: &str) -> Option<BiomeEffects>;} */
    Object level_biome_effects(Object... args);

    /** Side: both | Area: level_worldgen | Rust: {@code fn level_biome_in_tag(&self, level: LevelRef, biome: &str, tag: &str) -> Option<bool>;} */
    Object level_biome_in_tag(Object... args);

    /** Side: both | Area: level_worldgen | Rust: {@code fn level_biome_properties(&self, level: LevelRef, biome: &str) -> Option<BiomeProperties>;} */
    Object level_biome_properties(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_seed(&self, level: LevelRef) -> Option<i64>;} */
    Object level_seed(Object... args);

    /** Side: server | Area: level_worldgen | Rust: {@code fn level_generator_type(&self, level: LevelRef) -> Option<Identifier>;} */
    Object level_generator_type(Object... args);
}
