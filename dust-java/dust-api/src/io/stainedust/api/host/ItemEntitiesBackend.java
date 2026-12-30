package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemEntitiesBackend (5 methods).
 */
public interface ItemEntitiesBackend {
    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_stack( &self, item: ItemEntityRef, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;} */
    Object item_entity_stack(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_pickup_delay(&self, item: ItemEntityRef) -> Option<i32>;} */
    Object item_entity_pickup_delay(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_age(&self, item: ItemEntityRef) -> Option<i32>;} */
    Object item_entity_age(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_target(&self, item: ItemEntityRef) -> Option<u128>;} */
    Object item_entity_target(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_owner(&self, item: ItemEntityRef) -> Option<EntityRef>;} */
    Object item_entity_owner(Object... args);
}
