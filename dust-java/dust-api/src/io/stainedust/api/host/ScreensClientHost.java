package io.stainedust.api.host;

/**
 * Sunrise host area interface: ScreensClientHost (34 methods).
 */
public interface ScreensClientHost {
    /** Side: server | Area: screens | Rust: {@code fn add_toast(&self, toast: ModToast) -> Result<(), AddToastError>;} */
    Object add_toast(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn set_toasts_held(&self, held: bool) -> bool;} */
    Object set_toasts_held(Object... args);

    /** Side: server | Area: screens | Rust: {@code fn preset_editor_dimensions(&self) -> Option<Compound>;} */
    Object preset_editor_dimensions(Object... args);

    /** Side: server | Area: screens | Rust: {@code fn set_preset_editor_dimensions(&self, dimensions: Compound) -> bool;} */
    Object set_preset_editor_dimensions(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn screen_pos(&self) -> Option<[i32; 3]>; /// Side: client. /// Where the open screen draws outside its `rect`, and where mods draw /// over it: the recipe book's panel, the creative tab rows, the active /// effects beside the inventory, then whatever `screen_exclusion_areas` /// adds. Each is `[x, y, width, height]` in GUI pixels; an empty or /// non-finite one is dropped. A mod that lays out its own panels /// (a recipe viewer) keeps them clear of these. Client-side; empty with /// no screen up. fn screen_exclusion(&self) -> Vec<[f32; 4]>; /// Side: client. /// Where the visible toasts are (`ToastManager.visibleToasts`): one `[x, y, width, height]` /// in GUI pixels per toast, in vanilla's draw order, as the last frame drew it, slide-in /// included, so a toast still sliding in is partly or wholly off the right edge. A recipe /// viewer reflows its top-right panel around them. Empty with no toast shown, and while F1 /// hides the GUI (and so ordinary toasts); the now-playing music toast at the top left is not /// one of them. fn visible_toasts(&self) -> Vec<[f32; 4]>; /// Side: client. /// The full stack in the slot under the pointer on the open container or creative screen /// (`AbstractContainerScreen.getHoveredSlot().getItem()`), including creative catalog /// display slots; `None` over no slot, an empty slot, or with no container or creative /// screen open. fn screen_hovered_stack(&self) -> Option<ItemStack>;} */
    Object screen_pos(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn screen_slot(&self, menu: &str, slot: usize) -> Option<[f32; 2]>; /// Side: client. /// Moves menu slot `slot` of the open screen of mod menu type `menu` to `pos`, or /// deactivates/hides it with None, as a Java screen that lays its slots out again sets /// `Slot.x`/`Slot.y` or toggles `Slot.isActive()` (Tinkers' station layouts). `slot` /// ranges over `0..(container_len + player_slots + equipment)`, in menu order /// (`AbstractContainerMenu.addStandardInventorySlots`): `0..container_len` indexes /// `MenuScreenLayout::slots` (including slots declared `None` at open, which start /// inactive and may be activated later with `Some([x, y])`), and the `player_slots` the /// menu declared (`MenuScreenOpen::player_slots`) follow: the main inventory's three rows, /// then the hotbar. A player slot starts at the screen's `inventory_x`/`inventory_y` grid. /// A menu type declaring `player_equipment` adds 5 more (`equipment`; 0 otherwise): the /// armour from head to feet, from `armor_x`/`armor_y`, then the off hand at /// `offhand_x`/`offhand_y`. /// From the next frame the slot is a vanilla slot at that position: the hovered slot (the /// 18 by 18 box around it), its highlight, its contents, its empty-slot icon and the /// recipe book's ghost items; a hidden one is none of these, and is neither a drag target /// nor swapped by a number key. A position outside the image is allowed. The change lasts for this /// opening: closing the screen and opening it again (or a replacement, even one that reuses /// the same window id) starts every container and player slot from its declared place, /// shown. Any mod may read, move, activate or hide slots of the open screen for `menu`. /// This is client-only and the server never consults it: a locally hidden slot keeps its /// item and a shift-click from another slot may still fill it, which is the menu's own /// quick-move answer; nothing on the client filters that. It takes `&self`, so a screen /// callback may call it every frame; repeating a slot's current place changes nothing and /// costs no layout work. Each [`ScreenSlotRefusal`] leaves the layout unchanged. fn set_screen_slot( &self, menu: &str, slot: usize, pos: Option<[f32; 2]>, ) -> Result<(), ScreenSlotRefusal>;} */
    Object screen_slot(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn apply_screen_blur(&self) -> bool;} */
    Object apply_screen_blur(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn menu_blur_radius(&self) -> f32;} */
    Object menu_blur_radius(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn mod_screen_open(&mut self, mod_id: &str) -> bool;} */
    Object mod_screen_open(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn mod_screen_open_child(&mut self, mod_id: &str) -> bool;} */
    Object mod_screen_open_child(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn open_vanilla_screen_child(&mut self, target: ScreenTarget) -> bool;} */
    Object open_vanilla_screen_child(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn mod_screen_close(&mut self, mod_id: &str);} */
    Object mod_screen_close(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn mod_screen_open_over_menu(&mut self, mod_id: &str) -> bool;} */
    Object mod_screen_open_over_menu(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn set_pointer_grab(&self, grab: bool) -> bool;} */
    Object set_pointer_grab(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn pointer_grabbed(&self) -> bool;} */
    Object pointer_grabbed(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn open_context_menu(&mut self, at: [f32; 2], entries: Vec<ContextMenuEntry>) -> bool;} */
    Object open_context_menu(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn close_context_menu(&mut self) -> bool;} */
    Object close_context_menu(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn close_screen(&mut self) -> bool;} */
    Object close_screen(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn open_inventory(&mut self) -> bool;} */
    Object open_inventory(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn screen_widgets(&mut self) -> Option<&mut dyn ScreenWidgets>;} */
    Object screen_widgets(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn sign_editor(&self) -> Option<SignEditView>;} */
    Object sign_editor(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn mod_screen(&self) -> Option<&str>;} */
    Object mod_screen(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn screen_title(&self) -> Option<String>;} */
    Object screen_title(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn window_focused(&self) -> bool;} */
    Object window_focused(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn window_hovered(&self) -> bool;} */
    Object window_hovered(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn window_occluded(&self) -> bool;} */
    Object window_occluded(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn observed_screen_id(&self) -> Option<ScreenId>;} */
    Object observed_screen_id(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn debug_overlay_visible(&self) -> bool;} */
    Object debug_overlay_visible(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn reload_overlay_visible(&self) -> bool;} */
    Object reload_overlay_visible(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn set_debug_fps_text(&self, text: Option<&str>) -> bool;} */
    Object set_debug_fps_text(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn is_key_down(&self, key: &str) -> bool;} */
    Object is_key_down(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn hud_layer_bounds(&self, layer: &str) -> Result<Option<[f32; 4]>, LevelReadError>; /// Side: client. /// Whether the open screen currently captures keyboard typing in a focused text field or /// input-capturing widget (`Screen.isInputCaptured` / `EditBox.capturesInput`). False when no /// screen is open or while a context menu is open. fn is_input_captured(&self) -> bool;} */
    Object hud_layer_bounds(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn screen_focus(&self) -> Option<ScreenFocus>;} */
    Object screen_focus(Object... args);

    /** Side: client | Area: screens | Rust: {@code fn screen_targets(&self) -> ScreenTargets;} */
    Object screen_targets(Object... args);
}
