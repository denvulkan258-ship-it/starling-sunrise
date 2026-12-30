package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemEntitiesHost (1 methods).
 */
public interface ItemEntitiesHost {
    /** Side: both | Area: item_entities | Rust: {@code fn item_entity(&self, entity: EntityRef) -> Option<ItemEntityRef>;} */
    Object item_entity(Object... args);
}
