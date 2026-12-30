package io.stainedust.api.host;

/**
 * Sunrise host area interface: TextHost (5 methods).
 */
public interface TextHost {
    /** Side: both | Area: text | Rust: {@code fn text_string(&self, text: &Text) -> String;} */
    Object text_string(Object... args);

    /** Side: both | Area: text | Rust: {@code fn text_from_json(&self, json: &str) -> Result<Option<Text>, TextFormError>;} */
    Object text_from_json(Object... args);

    /** Side: both | Area: text | Rust: {@code fn text_to_nbt(&self, text: &Text) -> Result<Tag, TextFormError>;} */
    Object text_to_nbt(Object... args);

    /** Side: both | Area: text | Rust: {@code fn text_from_nbt(&self, tag: &Tag) -> Result<Option<Text>, TextFormError>;} */
    Object text_from_nbt(Object... args);

    /** Side: both | Area: text | Rust: {@code fn text_from_legacy(&self, legacy: &str) -> Result<Text, TextFormError>;} */
    Object text_from_legacy(Object... args);
}
