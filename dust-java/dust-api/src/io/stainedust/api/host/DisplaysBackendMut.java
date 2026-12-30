package io.stainedust.api.host;

/**
 * Sunrise host area interface: DisplaysBackendMut (22 methods).
 */
public interface DisplaysBackendMut {
    /** Side: server | Area: displays | Rust: {@code fn display_set_transformation( &mut self, display: DisplayRef, transformation: Transformation, ) -> bool;} */
    Object display_set_transformation(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_billboard(&mut self, display: DisplayRef, billboard: Billboard) -> bool;} */
    Object display_set_billboard(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_brightness(&mut self, display: DisplayRef, brightness: Option<(u8, u8)>) -> bool; /// Side: server. /// `Display.setViewRange`. Stores the given float; false if the display is unavailable. fn display_set_view_range(&mut self, display: DisplayRef, range: f32) -> bool;} */
    Object display_set_brightness(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_shadow_radius(&mut self, display: DisplayRef, radius: f32) -> bool;} */
    Object display_set_shadow_radius(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_shadow_strength(&mut self, display: DisplayRef, strength: f32) -> bool;} */
    Object display_set_shadow_strength(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_width(&mut self, display: DisplayRef, width: f32) -> bool;} */
    Object display_set_width(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_height(&mut self, display: DisplayRef, height: f32) -> bool;} */
    Object display_set_height(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_glow_color_override(&mut self, display: DisplayRef, color: i32) -> bool;} */
    Object display_set_glow_color_override(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_interpolation_duration(&mut self, display: DisplayRef, ticks: i32) -> bool;} */
    Object display_set_interpolation_duration(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_start_interpolation(&mut self, display: DisplayRef, ticks: i32) -> bool;} */
    Object display_set_start_interpolation(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_teleport_duration(&mut self, display: DisplayRef, ticks: i32) -> bool;} */
    Object display_set_teleport_duration(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_text(&mut self, display: DisplayRef, text: Text) -> Result<bool, TextFormError>;} */
    Object display_set_text(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_line_width(&mut self, display: DisplayRef, width: i32) -> bool;} */
    Object display_set_line_width(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_background(&mut self, display: DisplayRef, argb: i32) -> bool;} */
    Object display_set_background(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_text_opacity(&mut self, display: DisplayRef, opacity: i8) -> bool;} */
    Object display_set_text_opacity(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_text_shadow(&mut self, display: DisplayRef, on: bool) -> bool;} */
    Object display_set_text_shadow(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_see_through(&mut self, display: DisplayRef, on: bool) -> bool;} */
    Object display_set_see_through(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_default_background(&mut self, display: DisplayRef, on: bool) -> bool;} */
    Object display_set_default_background(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_alignment(&mut self, display: DisplayRef, alignment: TextAlignment) -> bool;} */
    Object display_set_alignment(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_block_state(&mut self, display: DisplayRef, state: BlockState) -> bool;} */
    Object display_set_block_state(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_item( &mut self, display: DisplayRef, stack: Option<ItemStack>, ) -> Result<bool, StackWriteError>;} */
    Object display_set_item(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_set_item_context( &mut self, display: DisplayRef, context: ItemDisplayContext, ) -> bool;} */
    Object display_set_item_context(Object... args);
}
