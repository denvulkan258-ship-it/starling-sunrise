package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemEntitiesBackendMut (8 methods).
 */
public interface ItemEntitiesBackendMut {
    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_set_stack( &mut self, item: ItemEntityRef, stack: Option<ItemStack>, ) -> Result<bool, StackWriteError>;} */
    Object item_entity_set_stack(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_set_pickup_delay(&mut self, item: ItemEntityRef, ticks: i32) -> bool;} */
    Object item_entity_set_pickup_delay(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_set_default_pickup_delay(&mut self, item: ItemEntityRef) -> bool;} */
    Object item_entity_set_default_pickup_delay(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_set_no_pickup_delay(&mut self, item: ItemEntityRef) -> bool;} */
    Object item_entity_set_no_pickup_delay(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_set_never_pickup(&mut self, item: ItemEntityRef) -> bool;} */
    Object item_entity_set_never_pickup(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn item_entity_set_target(&mut self, item: ItemEntityRef, target: Option<u128>) -> bool;} */
    Object item_entity_set_target(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn player_touch_item( &mut self, player: PlayerRef, item: ItemEntityRef, ) -> Result<u32, PickupError>;} */
    Object player_touch_item(Object... args);

    /** Side: server | Area: item_entities | Rust: {@code fn player_touch_orb( &mut self, player: PlayerRef, orb: ExperienceOrbRef, ) -> Result<bool, PickupError>;} */
    Object player_touch_orb(Object... args);
}
