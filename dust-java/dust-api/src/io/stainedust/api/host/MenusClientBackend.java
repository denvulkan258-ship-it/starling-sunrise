package io.stainedust.api.host;

/**
 * Sunrise host area interface: MenusClientBackend (3 methods).
 */
public interface MenusClientBackend {
    /** Side: client | Area: menus | Rust: {@code fn menu_slot_boxes(&self, menu: MenuRef) -> Option<Vec<Option<[f32; 4]>>>; /// Side: client. /// The creative item or search tab's catalog cells (`ItemPickerMenu`'s 45 /// `CustomCreativeSlot`s, 9 by 5, left to right then top to bottom), which /// [`MenuRef::slot_boxes`] leaves out because they are not `InventoryMenu`'s slots. /// Each cell is its box (`[x, y, width, height]` in GUI pixels, as `slot_boxes` gives: /// `leftPos`/`topPos` plus `9 + column * 18`, `18 + row * 18`, 16x16) and the stack it /// shows from the tab's list scrolled to its first visible row (`scrollTo`: list index /// `first_row * 9 + cell`), components included; `None` for a cell past the list's end. /// `Some` of an empty list on the creative inventory tab, which shows no catalog. /// Returns `None` for a stale menu, another screen, or no window. /// Built per call; read it in the frame that draws over it. fn menu_creative_catalog(&self, menu: MenuRef) -> Option<Vec<([f32; 4], Option<ItemStack>)>>; /// Side: client. /// Slot roles from the client layout and content menu declaration, in menu order. /// The length equals `slot_count`. Machine inputs (including fuel and brewing /// bottle slots) are `Input`; unknown roles are `Other`. Roles describe neither /// server backing nor rules for accepting items. Returns `None` outside /// a world, without an open menu, for stale/foreign menus or missing content types. /// Game types with no known slot count return `None`; workstations without /// classified layouts give all `Other` when their count is known. Creative returns the underlying inventory menu, not tab wrappers: /// read the screen type to distinguish them. Stable until the menu changes. /// Built per call with one Vec allocation and a table lookup; cache for the menu. fn menu_slot_kinds(&self, menu: MenuRef) -> Option<Vec<MenuSlotKind>>;} */
    Object menu_slot_boxes(Object... args);

    /** Side: client | Area: menus | Rust: {@code fn menu_merchant_offers( &self, menu: MenuRef, ) -> Result<Option<Vec<MerchantOffer>>, LevelReadError>;} */
    Object menu_merchant_offers(Object... args);

    /** Side: client | Area: menus | Rust: {@code fn menu_quick_craft_slot_count(&self, menu: MenuRef) -> Option<usize>;} */
    Object menu_quick_craft_slot_count(Object... args);
}
