package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerInventoryBackend (3 methods).
 */
public interface PlayerInventoryBackend {
    /** Side: both | Area: player_inventory | Rust: {@code fn player_selected_slot(&self, player: PlayerRef) -> Option<usize>;} */
    Object player_selected_slot(Object... args);

    /** Side: both | Area: player_inventory | Rust: {@code fn player_inventory_slots( &self, player: PlayerRef, read: &mut dyn for<'a> FnMut(InventoryView<'a>), ) -> Option<()>;} */
    Object player_inventory_slots(Object... args);

    /** Side: server | Area: player_inventory | Rust: {@code fn player_ender_chest( &self, player: PlayerRef, read: &mut dyn for<'a> FnMut(InventoryView<'a>), ) -> Option<()>;} */
    Object player_ender_chest(Object... args);
}
