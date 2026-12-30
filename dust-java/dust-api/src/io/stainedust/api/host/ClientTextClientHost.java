package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientTextClientHost (6 methods).
 */
public interface ClientTextClientHost {
    /** Side: client | Area: client_text | Rust: {@code fn visit_text_visual_order( &self, text: &Text, visit: &mut dyn FnMut(VisualTextCharacterRef<'_>) -> bool, ) -> bool;} */
    Object visit_text_visual_order(Object... args);

    /** Side: server | Area: client_text | Rust: {@code fn visit_text_lines( &self, text: &Text, spec: TextLayoutSpec, visit: &mut dyn FnMut(TextLine<'_>), ) -> Result<TextLayoutSize, TextLayoutError>;} */
    Object visit_text_lines(Object... args);

    /** Side: client | Area: client_text | Rust: {@code fn text_width(&self, text: &Text) -> i32;} */
    Object text_width(Object... args);

    /** Side: client | Area: client_text | Rust: {@code fn text_split(&self, text: &Text, width: i32) -> Vec<Text>;} */
    Object text_split(Object... args);

    /** Side: client | Area: client_text | Rust: {@code fn language_right_to_left(&self) -> bool;} */
    Object language_right_to_left(Object... args);

    /** Side: client | Area: client_text | Rust: {@code fn prepare_text( &self, text: &Text, options: WorldTextOptions, ) -> Result<TextMeshRef, TextMeshError>;} */
    Object prepare_text(Object... args);
}
