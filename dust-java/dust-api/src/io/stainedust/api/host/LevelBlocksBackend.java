package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelBlocksBackend (13 methods).
 */
public interface LevelBlocksBackend {
    /** Side: server | Area: level_blocks | Rust: {@code fn level_with_capability_site( &self, at: BlockSide, visit: &mut dyn FnMut(&dyn LevelHost, BlockCapabilitySite), ) -> Result<(), LevelReadError>;} */
    Object level_with_capability_site(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_can_survive( &self, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> Result<bool, LevelReadError>;} */
    Object level_can_survive(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_state_for_placement( &self, level: LevelRef, block: BlockKey, context: &PlacementContext, ) -> Result<Option<BlockState>, PlacementStateError>;} */
    Object level_state_for_placement(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_fire_odds( &self, level: LevelRef, pos: [i32; 3], state: BlockState, face: Direction, ) -> Result<(i32, i32), LevelReadError>;} */
    Object level_fire_odds(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_friction( &self, level: LevelRef, pos: [i32; 3], state: BlockState, entity: Option<EntityRef>, ) -> Result<Option<f32>, LevelReadError>;} */
    Object level_friction(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_get_enchant_power_bonus( &self, level: LevelRef, pos: [i32; 3], state: BlockState, table_pos: [i32; 3], ) -> Result<f32, LevelReadError>;} */
    Object level_get_enchant_power_bonus(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_block_break_speed( &self, level: LevelRef, pos: [i32; 3], tool: Option<&ItemStack>, ) -> Option<f32>;} */
    Object level_block_break_speed(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_block_state(&self, level: LevelRef, pos: [i32; 3]) -> Option<BlockState>;} */
    Object level_block_state(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_block_transform( &self, level: LevelRef, player: PlayerRef, hand: Hand, stack: &ItemStack, pos: [i32; 3], hit: BlockHit, ) -> Option<BlockTransformPreview>;} */
    Object level_block_transform(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_block(&self, level: LevelRef, pos: [i32; 3]) -> Option<BlockKey>;} */
    Object level_block(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_block_property(&self, level: LevelRef, pos: [i32; 3], key: &str) -> Option<&str>;} */
    Object level_block_property(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_connection_group( &self, level: LevelRef, pos: [i32; 3], ) -> Result<Option<u64>, LevelReadError>;} */
    Object level_connection_group(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_appearance( &self, level: LevelRef, pos: [i32; 3], ) -> Result<Option<Appearance>, LevelReadError>;} */
    Object level_appearance(Object... args);
}
