package io.stainedust.api.host;

/**
 * Sunrise host area interface: MenusBackendMut (6 methods).
 */
public interface MenusBackendMut {
    /** Side: server | Area: menus | Rust: {@code fn menu_probe_slot_holds( &mut self, menu: MenuRef, slot: usize, stack: &ItemStack, ) -> Result<Option<u32>, LevelReadError>;} */
    Object menu_probe_slot_holds(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_probe_slot_gives( &mut self, menu: MenuRef, slot: usize, ) -> Result<Option<bool>, LevelReadError>;} */
    Object menu_probe_slot_gives(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_close_container(&mut self, menu: MenuRef) -> bool;} */
    Object menu_close_container(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_set_data_slot( &mut self, menu: MenuRef, index: usize, value: i32, ) -> Result<bool, MenuDataRefusal>;} */
    Object menu_set_data_slot(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_set_items( &mut self, menu: MenuRef, items: Vec<Option<ItemStack>>, ) -> Result<(), MenuItemsRefusal>;} */
    Object menu_set_items(Object... args);

    /** Side: server | Area: menus | Rust: {@code fn menu_back_slots( &mut self, menu: MenuRef, places: Vec<MenuSlotPlace>, ) -> Result<(), MenuSlotBackRefusal>;} */
    Object menu_back_slots(Object... args);
}
