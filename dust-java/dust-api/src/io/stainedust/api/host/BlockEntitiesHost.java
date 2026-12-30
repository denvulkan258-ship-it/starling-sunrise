package io.stainedust.api.host;

/**
 * Sunrise host area interface: BlockEntitiesHost (2 methods).
 */
public interface BlockEntitiesHost {
    /** Side: both | Area: block_entities | Rust: {@code fn block_entity(&self, level: LevelRef, pos: [i32; 3]) -> Option<BlockEntityRef>;} */
    Object block_entity(Object... args);

    /** Side: both | Area: block_entities | Rust: {@code fn block_entity_identity(&self, level: LevelRef, pos: [i32; 3]) -> Option<BlockEntityRef>;} */
    Object block_entity_identity(Object... args);
}
