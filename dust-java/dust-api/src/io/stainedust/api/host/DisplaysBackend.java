package io.stainedust.api.host;

/**
 * Sunrise host area interface: DisplaysBackend (24 methods).
 */
public interface DisplaysBackend {
    /** Side: server | Area: displays | Rust: {@code fn display_kind(&self, display: DisplayRef) -> Option<DisplayKind>;} */
    Object display_kind(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_transformation(&self, display: DisplayRef) -> Option<Transformation>;} */
    Object display_transformation(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_billboard(&self, display: DisplayRef) -> Option<Billboard>;} */
    Object display_billboard(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_brightness(&self, display: DisplayRef) -> Option<(u8, u8)>;} */
    Object display_brightness(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_view_range(&self, display: DisplayRef) -> Option<f32>;} */
    Object display_view_range(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_shadow_radius(&self, display: DisplayRef) -> Option<f32>;} */
    Object display_shadow_radius(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_shadow_strength(&self, display: DisplayRef) -> Option<f32>;} */
    Object display_shadow_strength(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_width(&self, display: DisplayRef) -> Option<f32>;} */
    Object display_width(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_height(&self, display: DisplayRef) -> Option<f32>;} */
    Object display_height(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_glow_color_override(&self, display: DisplayRef) -> Option<i32>;} */
    Object display_glow_color_override(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_interpolation_duration(&self, display: DisplayRef) -> Option<i32>;} */
    Object display_interpolation_duration(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_start_interpolation(&self, display: DisplayRef) -> Option<i32>;} */
    Object display_start_interpolation(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_teleport_duration(&self, display: DisplayRef) -> Option<i32>;} */
    Object display_teleport_duration(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_text(&self, display: DisplayRef) -> Result<Option<Text>, TextFormError>;} */
    Object display_text(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_line_width(&self, display: DisplayRef) -> Option<i32>;} */
    Object display_line_width(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_background(&self, display: DisplayRef) -> Option<i32>;} */
    Object display_background(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_text_opacity(&self, display: DisplayRef) -> Option<i8>;} */
    Object display_text_opacity(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_text_shadow(&self, display: DisplayRef) -> Option<bool>;} */
    Object display_text_shadow(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_see_through(&self, display: DisplayRef) -> Option<bool>;} */
    Object display_see_through(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_default_background(&self, display: DisplayRef) -> Option<bool>;} */
    Object display_default_background(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_alignment(&self, display: DisplayRef) -> Option<TextAlignment>;} */
    Object display_alignment(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_block_state(&self, display: DisplayRef) -> Option<BlockState>;} */
    Object display_block_state(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_item_stack( &self, display: DisplayRef, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;} */
    Object display_item_stack(Object... args);

    /** Side: server | Area: displays | Rust: {@code fn display_item_context(&self, display: DisplayRef) -> Option<ItemDisplayContext>;} */
    Object display_item_context(Object... args);
}
