package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerInventoryBackendMut (5 methods).
 */
public interface PlayerInventoryBackendMut {
    /** Side: server | Area: player_inventory | Rust: {@code fn player_set_selected_slot(&mut self, player: PlayerRef, slot: usize) -> bool;} */
    Object player_set_selected_slot(Object... args);

    /** Side: server | Area: player_inventory | Rust: {@code fn player_drop_stack( &mut self, player: PlayerRef, stack: ItemStack, thrown_by_player: bool, ) -> Result<Option<ItemStack>, StackWriteError>;} */
    Object player_drop_stack(Object... args);

    /** Side: server | Area: player_inventory | Rust: {@code fn player_set_inventory_slot( &mut self, player: PlayerRef, slot: u32, stack: Option<ItemStack>, ) -> Result<(), PlayerDataRefusal>;} */
    Object player_set_inventory_slot(Object... args);

    /** Side: server | Area: player_inventory | Rust: {@code fn player_set_ender_chest_slot( &mut self, player: PlayerRef, slot: u32, stack: Option<ItemStack>, ) -> Result<(), PlayerDataRefusal>;} */
    Object player_set_ender_chest_slot(Object... args);

    /** Side: server | Area: player_inventory | Rust: {@code fn player_give_stack( &mut self, player: PlayerRef, stack: ItemStack, ) -> Result<Option<ItemStack>, PlayerDataRefusal>;} */
    Object player_give_stack(Object... args);
}
