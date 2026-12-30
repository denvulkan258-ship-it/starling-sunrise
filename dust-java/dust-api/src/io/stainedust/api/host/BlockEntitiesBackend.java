package io.stainedust.api.host;

/**
 * Sunrise host area interface: BlockEntitiesBackend (9 methods).
 */
public interface BlockEntitiesBackend {
    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_kind(&self, entity: BlockEntityRef) -> Option<BlockEntityTypeKey>;} */
    Object block_entity_kind(Object... args);

    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_position(&self, entity: BlockEntityRef) -> Option<[i32; 3]>; /// Side: both. /// The block entity's level. fn block_entity_level(&self, entity: BlockEntityRef) -> Option<LevelRef>;} */
    Object block_entity_position(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn level_block_entities( &self, level: LevelRef, min: [i32; 3], max: [i32; 3], ) -> Option<Vec<BlockEntityAt>>;} */
    Object level_block_entities(Object... args);

    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_data(&self, entity: BlockEntityRef) -> Option<Compound>;} */
    Object block_entity_data(Object... args);

    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_lock(&self, entity: BlockEntityRef) -> Option<&Compound>;} */
    Object block_entity_lock(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_name(&self, entity: BlockEntityRef) -> Option<String>;} */
    Object block_entity_name(Object... args);

    /** Side: server | Area: block_entities | Rust: {@code fn block_entity_viewers(&self, entity: BlockEntityRef) -> Option<Vec<PlayerRef>>;} */
    Object block_entity_viewers(Object... args);

    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_data_slots(&self, entity: BlockEntityRef) -> Option<Vec<i32>>;} */
    Object block_entity_data_slots(Object... args);

    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_item_slot( &self, entity: BlockEntityRef, slot: u32, ) -> Result<Option<ItemStack>, BlockEntityItemError>;} */
    Object block_entity_item_slot(Object... args);
}
