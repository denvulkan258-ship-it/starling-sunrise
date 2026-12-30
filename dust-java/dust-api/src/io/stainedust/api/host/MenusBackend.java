package io.stainedust.api.host;

/**
 * Sunrise host area interface: MenusBackend (13 methods).
 */
public interface MenusBackend {
    /** Side: server | Area: menus | Rust: {@code fn menu_container_id(&self, menu: MenuRef) -> Option<i32>;} */
    Object menu_container_id(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_opening(&self, menu: MenuRef) -> Option<MenuOpening>;} */
    Object menu_opening(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_still_valid(&self, menu: MenuRef) -> Option<bool>;} */
    Object menu_still_valid(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_kind(&self, menu: MenuRef) -> Option<Option<String>>;} */
    Object menu_kind(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_slot_count(&self, menu: MenuRef) -> Option<usize>;} */
    Object menu_slot_count(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_slot(&self, menu: MenuRef, slot: usize) -> Option<Option<ItemStack>>;} */
    Object menu_slot(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_carried(&self, menu: MenuRef) -> Option<Option<ItemStack>>;} */
    Object menu_carried(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_state_id(&self, menu: MenuRef) -> Option<i32>;} */
    Object menu_state_id(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_slot_backing(&self, menu: MenuRef, slot: usize) -> Option<MenuSlotBacking>;} */
    Object menu_slot_backing(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_slot_holds(&self, menu: MenuRef, slot: usize, stack: &ItemStack) -> Option<u32>;} */
    Object menu_slot_holds(Object... args);

    /** Side: both | Area: menus | Rust: {@code fn menu_slot_gives(&self, menu: MenuRef, slot: usize) -> Option<bool>;} */
    Object menu_slot_gives(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_slot_holds_with_stack( &self, menu: MenuRef, slot: usize, stack: &ItemStack, ) -> Option<u32>;} */
    Object menu_slot_holds_with_stack(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_slot_gives_with_stack( &self, menu: MenuRef, slot: usize, stack: &ItemStack, ) -> Option<bool>;} */
    Object menu_slot_gives_with_stack(Object... args);
}
