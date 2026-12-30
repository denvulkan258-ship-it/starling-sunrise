package io.stainedust.api.host;

/**
 * Sunrise host area interface: BlockStatesBackend (56 methods).
 */
public interface BlockStatesBackend {
    /** Side: both | Area: block_states | Rust: {@code fn block_weathering_age(&self, state: BlockState) -> Option<WeatheringAge>;} */
    Object block_weathering_age(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_next_weathering_stage(&self, state: BlockState) -> Option<BlockState>;} */
    Object block_next_weathering_stage(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_previous_weathering_stage(&self, state: BlockState) -> Option<BlockState>;} */
    Object block_previous_weathering_stage(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_waxed(&self, state: BlockState) -> Option<BlockState>;} */
    Object block_state_waxed(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_unwaxed(&self, state: BlockState) -> Option<BlockState>;} */
    Object block_state_unwaxed(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_name(&self, block: BlockKey) -> Result<&str, BlockStateError>;} */
    Object block_metadata_name(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_property( &self, state: BlockState, name: &str, ) -> Result<Option<&str>, BlockStateError>;} */
    Object block_metadata_property(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_visit_properties( &self, state: BlockState, visit: &mut dyn FnMut(&str, &str), ) -> Result<(), BlockStateError>;} */
    Object block_metadata_visit_properties(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_with( &self, state: BlockState, name: &str, value: &str, ) -> Result<BlockState, BlockStateError>;} */
    Object block_metadata_with(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_of( &self, block: BlockKey, properties: &[StateConstraint], ) -> Result<BlockState, BlockStateError>;} */
    Object block_metadata_of(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_key(&self, id: &str) -> Option<BlockKey>;} */
    Object block_metadata_key(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_state_definition( &self, block: BlockKey, ) -> Result<StateProperties<'_>, BlockStateError>;} */
    Object block_metadata_state_definition(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_metadata_snapshot(&self) -> Option<std::sync::Arc<dyn BlockMetadata + Send + Sync>>;} */
    Object block_metadata_snapshot(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_replaceable(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_replaceable(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_destroy_speed(&self, state: BlockState) -> Option<f32>;} */
    Object block_state_destroy_speed(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_correct_tool_for_drops( &self, stack: &ItemStack, state: BlockState, ) -> Option<bool>;} */
    Object block_state_correct_tool_for_drops(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_requires_correct_tool(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_requires_correct_tool(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_explosion_resistance(&self, state: BlockState) -> Option<f32>;} */
    Object block_state_explosion_resistance(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_sound(&self, state: BlockState) -> Option<BlockSoundType>;} */
    Object block_state_sound(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_has_block_entity(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_has_block_entity(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_map_color(&self, state: BlockState) -> Option<u8>;} */
    Object block_state_map_color(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_map_color_rgba(&self, packed: u8) -> Option<[u8; 4]>; /// Side: both. /// `BlockState.getLightEmission()`: the light level the state gives off, 0 to 15 (a torch 14, /// glowstone 15, stone 0). The state's own value: a block that declares `dynamic_light` /// answers per cell through its parts, which this does not ask. None for an unknown state. fn block_state_light_emission(&self, state: BlockState) -> Option<u8>;} */
    Object block_state_map_color_rgba(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_friction(&self, state: BlockState) -> Option<f32>;} */
    Object block_state_friction(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_speed_factor(&self, state: BlockState) -> Option<f32>;} */
    Object block_state_speed_factor(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_jump_factor(&self, state: BlockState) -> Option<f32>;} */
    Object block_state_jump_factor(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_collision(&self, state: BlockState) -> Option<StateCollision>;} */
    Object block_state_collision(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_landing(&self, state: BlockState) -> Option<BlockLanding>;} */
    Object block_state_landing(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_path_type(&self, state: BlockState) -> Option<PathType>;} */
    Object block_state_path_type(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_solid_render(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_solid_render(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_solid(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_solid(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_collision_is_full_block(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_collision_is_full_block(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_poi_type(&self, state: BlockState) -> Option<Identifier>;} */
    Object block_state_poi_type(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_propagates_skylight_down(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_propagates_skylight_down(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_air(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_air(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_fire(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_fire(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_redstone_conductor(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_redstone_conductor(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_light_dampening(&self, state: BlockState) -> Option<u8>;} */
    Object block_state_light_dampening(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_suffocating(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_suffocating(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_valid_spawn(&self, state: BlockState, entity_type: &str) -> Option<bool>;} */
    Object block_state_is_valid_spawn(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_class( &self, state: BlockState, class: BlockClass, ) -> Result<Option<bool>, LevelReadError>;} */
    Object block_state_class(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_liquid_block_container(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_liquid_block_container(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_is_simple_waterlogged(&self, state: BlockState) -> Option<bool>;} */
    Object block_state_is_simple_waterlogged(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_piston_push_reaction( &self, state: BlockState, ) -> Result<Option<PushReaction>, LevelReadError>;} */
    Object block_state_piston_push_reaction(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_states_of(&self, block: BlockKey) -> Option<BlockStateRange>;} */
    Object block_states_of(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_definition(&self, block: BlockKey) -> Option<StateProperties<'_>>;} */
    Object block_state_definition(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_matches( &self, state: BlockState, block: BlockKey, constraints: &[StateConstraint], ) -> Option<Result<bool, StateMatchError>>;} */
    Object block_state_matches(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_state_definition(&self, fluid: FluidKey) -> Option<FluidDefinition<'_>>;} */
    Object fluid_state_definition(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_type_properties(&self, fluid: FluidKey) -> Option<FluidTypeProperties>;} */
    Object fluid_type_properties(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_legacy_block(&self, state: FluidState) -> Option<BlockState>;} */
    Object fluid_legacy_block(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_outline(&self, state: BlockState) -> Result<Option<&[[f64; 6]]>, LevelReadError>; /// Side: both. /// The fluid state `state` holds (`BlockState.getFluidState`): water for a waterlogged state, /// the empty fluid for most. None for an id no state has. fn block_state_fluid_state( &self, state: BlockState, ) -> Result<Option<FluidState>, LevelReadError>;} */
    Object block_state_outline(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_is_same(&self, fluid: FluidKey, other: FluidKey) -> Result<bool, LevelReadError>;} */
    Object fluid_is_same(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_bucket(&self, fluid: FluidKey) -> Result<Option<ItemKey>, LevelReadError>;} */
    Object fluid_bucket(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn bucket_fluid(&self, bucket: ItemKey) -> Result<Option<FluidKey>, LevelReadError>;} */
    Object bucket_fluid(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_pickup_sound(&self, fluid: FluidKey) -> Result<Option<&'static str>, LevelReadError>;} */
    Object fluid_pickup_sound(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_empty_sound(&self, fluid: FluidKey) -> Result<Option<&'static str>, LevelReadError>;} */
    Object fluid_empty_sound(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn fluid_state_validate( &self, fluid: FluidKey, constraints: &[StateConstraint], ) -> Result<(), FluidStateError>;} */
    Object fluid_state_validate(Object... args);
}
