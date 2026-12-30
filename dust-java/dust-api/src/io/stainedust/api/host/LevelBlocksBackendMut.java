package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelBlocksBackendMut (14 methods).
 */
public interface LevelBlocksBackendMut {
    /** Side: server | Area: level_blocks | Rust: {@code fn level_set_block_property( &mut self, level: LevelRef, pos: [i32; 3], key: &str, value: &str, flags: BlockUpdateFlags, ) -> Result<bool, LevelWriteError>;} */
    Object level_set_block_property(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_dispense_default( &mut self, level: LevelRef, pos: [i32; 3], facing: Direction, stack: ItemStack, ) -> Result<Option<ItemStack>, LevelWriteError>;} */
    Object level_dispense_default(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_dispense_with_remainder( &mut self, level: LevelRef, pos: [i32; 3], facing: Direction, stack: ItemStack, remainder: ItemStack, ) -> Result<Option<ItemStack>, LevelWriteError>;} */
    Object level_dispense_with_remainder(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_set_block( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, flags: BlockUpdateFlags, ) -> Result<bool, LevelWriteError>;} */
    Object level_set_block(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_update_from_neighbour_shapes( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> Result<BlockState, LevelWriteError>;} */
    Object level_update_from_neighbour_shapes(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_place_block( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, update_neighbour_shapes: bool, ) -> Result<bool, LevelWriteError>;} */
    Object level_place_block(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_set_placed_by( &mut self, level: LevelRef, pos: [i32; 3], stack: Option<&ItemStack>, ) -> Result<bool, LevelWriteError>;} */
    Object level_set_placed_by(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_remove_block(&mut self, level: LevelRef, pos: [i32; 3], moved: bool) -> bool;} */
    Object level_remove_block(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_destroy_block( &mut self, level: LevelRef, pos: [i32; 3], drop: bool, tool: Option<&ItemStack>, breaker: Option<EntityRef>, collect: bool, ) -> Result<Option<Vec<ItemStack>>, StackWriteError>;} */
    Object level_destroy_block(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_drop_resources( &mut self, level: LevelRef, pos: [i32; 3], tool: Option<&ItemStack>, breaker: Option<EntityRef>, collect: bool, ) -> Result<Option<Vec<ItemStack>>, StackWriteError>;} */
    Object level_drop_resources(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_block_drops( &mut self, level: LevelRef, pos: [i32; 3], tool: Option<&ItemStack>, entity: Option<EntityRef>, ) -> Result<Option<Vec<ItemStack>>, StackWriteError>;} */
    Object level_block_drops(Object... args);

    /** Side: both | Area: level_blocks | Rust: {@code fn level_bone_meal(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_bone_meal(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_set_connection_group( &mut self, level: LevelRef, pos: [i32; 3], group: Option<u64>, ) -> Result<bool, LevelWriteError>;} */
    Object level_set_connection_group(Object... args);

    /** Side: server | Area: level_blocks | Rust: {@code fn level_set_appearance( &mut self, level: LevelRef, pos: [i32; 3], appearance: Option<Appearance>, ) -> Result<bool, LevelWriteError>;} */
    Object level_set_appearance(Object... args);
}
