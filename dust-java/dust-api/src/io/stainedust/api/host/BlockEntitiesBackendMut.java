package io.stainedust.api.host;

/**
 * Sunrise host area interface: BlockEntitiesBackendMut (16 methods).
 */
public interface BlockEntitiesBackendMut {
    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_sync(&mut self, entity: BlockEntityRef) -> Result<(), LevelWriteError>;} */
    Object block_entity_sync(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_lock( &mut self, entity: BlockEntityRef, lock: Option<Compound>, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_set_lock(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_merge_data( &mut self, entity: BlockEntityRef, data: Compound, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_merge_data(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_replace_data( &mut self, entity: BlockEntityRef, data: Compound, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_replace_data(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_loot_table( &mut self, entity: BlockEntityRef, table: &str, seed: i64, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_set_loot_table(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_unpack_loot_table( &mut self, entity: BlockEntityRef, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_unpack_loot_table(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_merge_data_quiet( &mut self, entity: BlockEntityRef, data: Compound, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_merge_data_quiet(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_replace_data_quiet( &mut self, entity: BlockEntityRef, data: Compound, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_replace_data_quiet(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_changed( &mut self, entity: BlockEntityRef, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_set_changed(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_watch_contents( &mut self, entity: BlockEntityRef, source: BlockPos, enabled: bool, ) -> Result<(), ContentsWatchError>;} */
    Object block_entity_watch_contents(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_name( &mut self, entity: BlockEntityRef, name: Option<&str>, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_set_name(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_shapes( &mut self, entity: BlockEntityRef, shapes: Option<BlockEntityShapes>, ) -> Result<bool, BlockEntityShapesError>;} */
    Object block_entity_set_shapes(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_data_slot( &mut self, entity: BlockEntityRef, slot: u32, value: i32, ) -> Result<bool, BlockEntityError>;} */
    Object block_entity_set_data_slot(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_data_slots( &mut self, entity: BlockEntityRef, values: Vec<i32>, ) -> Result<bool, BlockEntityDataError>;} */
    Object block_entity_set_data_slots(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_set_item_slot( &mut self, entity: BlockEntityRef, tx: &TransactionContext, slot: u32, stack: Option<ItemStack>, ) -> Result<bool, BlockEntityItemError>;} */
    Object block_entity_set_item_slot(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_remove(&mut self, entity: BlockEntityRef) -> Result<(), BlockEntityError>;} */
    Object block_entity_remove(Object... args);
}
