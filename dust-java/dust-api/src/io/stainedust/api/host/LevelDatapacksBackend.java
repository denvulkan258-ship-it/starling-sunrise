package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelDatapacksBackend (7 methods).
 */
public interface LevelDatapacksBackend {
    /** Side: both | Area: level_datapacks | Rust: {@code fn level_visit_datapack_entries( &self, level: LevelRef, registry: &str, visit: &mut dyn FnMut(&str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, DatapackReadError>;} */
    Object level_visit_datapack_entries(Object... args);

    /** Side: both | Area: level_datapacks | Rust: {@code fn level_datapack_read( &self, level: LevelRef, registry: &str, entry: &str, visit: &mut dyn FnMut(&DatapackEntry), ) -> Result<(), DatapackReadError>;} */
    Object level_datapack_read(Object... args);

    /** Side: both | Area: level_datapacks | Rust: {@code fn datapack_int_provider_sample( &self, value: IntProviderValue, random: &mut dyn RandomSource, ) -> Result<i32, DatapackValueError>;} */
    Object datapack_int_provider_sample(Object... args);

    /** Side: both | Area: level_datapacks | Rust: {@code fn datapack_block_state_provider_state( &self, value: BlockStateProviderValue, level: LevelRef, random: &mut dyn RandomSource, pos: [i32; 3], ) -> Result<BlockState, DatapackValueError>;} */
    Object datapack_block_state_provider_state(Object... args);

    /** Side: both | Area: level_datapacks | Rust: {@code fn datapack_block_predicate_test( &self, value: BlockPredicateValue, level: LevelRef, pos: [i32; 3], ) -> Result<bool, DatapackValueError>;} */
    Object datapack_block_predicate_test(Object... args);

    /** Side: both | Area: level_datapacks | Rust: {@code fn datapack_holder_set_contains( &self, value: HolderSetValue, block: BlockKey, ) -> Result<bool, DatapackValueError>;} */
    Object datapack_holder_set_contains(Object... args);

    /** Side: server | Area: level_datapacks | Rust: {@code fn level_recipe_for( &self, level: LevelRef, recipe_type: &Identifier, inputs: &RecipeInput, ) -> Result<Option<RecipeMatch>, RecipeLookupError>;} */
    Object level_recipe_for(Object... args);
}
