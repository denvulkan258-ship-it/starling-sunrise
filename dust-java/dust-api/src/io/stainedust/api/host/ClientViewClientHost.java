package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientViewClientHost (22 methods).
 */
public interface ClientViewClientHost {
    /** Side: client | Area: client_view | Rust: {@code fn gui_ticks(&self) -> i32;} */
    Object gui_ticks(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn gui_status_heights(&self) -> Option<[i32; 2]>; /// Side: client. /// Sets the HUD status columns' heights, left and right in GUI pixels above the bottom /// edge, as assigning NeoForge's `Hud.leftHeight` and `rightHeight` does: the vanilla rows /// that draw after the current layer start from them, and add their own height on top. A /// layer placed `Below` `minecraft:vehicle_health` that raises the right column moves the /// mount's hearts and the air row up; a wrapper that sets them before `draw_previous` moves /// the row it wraps. Rows already drawn stay where they are, and both columns go back to 39 /// at the start of each HUD pass. `gui_status_heights` reads the new heights at once. False, /// setting nothing, outside the HUD layer pass. fn set_gui_status_heights(&self, heights: [i32; 2]) -> bool;} */
    Object gui_status_heights(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn hud_mode(&self) -> HudMode;} */
    Object hud_mode(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn set_hud_mode(&mut self, mode: HudMode);} */
    Object set_hud_mode(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn set_overlay_message(&mut self, line: Text, animate_color: bool) -> Result<(), TextFormError>; /// Side: client. /// The window's camera type (`Options.getCameraType`), including its latest pending request. fn camera_type(&self) -> CameraType;} */
    Object set_overlay_message(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn set_camera_type(&self, camera_type: CameraType);} */
    Object set_camera_type(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn is_paused(&self) -> bool;} */
    Object is_paused(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn clock(&self) -> Option<Clock>;} */
    Object clock(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn tick_rate(&self) -> Option<ClientTickRate>;} */
    Object tick_rate(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn raycast(&self, distance: f32) -> Option<Hit>;} */
    Object raycast(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn view_hit(&self) -> Option<(f32, Hit)>;} */
    Object view_hit(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn camera(&self) -> Option<Camera>;} */
    Object camera(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn project(&self, at: [f64; 3]) -> Option<[f32; 3]>; /// Side: client. /// The local player's ordinary item use as the client sees it: the hand, ticks used and /// ticks left (`isUsingItem`, `getUsedItemHand`, `getTicksUsingItem`, /// `getUseItemRemainingTicks`). None when the player uses no item or no client world is open. /// Does not report input intercepted by [`crate::ClientItemUseBehavior`]. Sends nothing. fn local_item_use(&self) -> Option<ItemUse>;} */
    Object project(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn set_local_rotation(&mut self, yaw: f32, pitch: f32) -> Result<(), LocalRotationError>;} */
    Object set_local_rotation(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn turn_player(&mut self, dx: f64, dy: f64) -> bool;} */
    Object turn_player(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn camera_entity(&self) -> Option<EntityRef>;} */
    Object camera_entity(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn set_camera_entity(&mut self, entity: EntityRef) -> bool;} */
    Object set_camera_entity(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn crosshair_target(&self) -> Option<CrosshairTarget>;} */
    Object crosshair_target(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn jumpable_vehicle(&self) -> Option<EntityRef>;} */
    Object jumpable_vehicle(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn jump_riding_scale(&self) -> f32;} */
    Object jump_riding_scale(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn has_waypoints(&self) -> bool;} */
    Object has_waypoints(Object... args);

    /** Side: client | Area: client_view | Rust: {@code fn mining_destroy_delay(&self) -> u32;} */
    Object mining_destroy_delay(Object... args);
}
