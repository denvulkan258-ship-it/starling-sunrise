package io.stainedust.api.host;

/**
 * Sunrise host area interface: ConfigClientHost (4 methods).
 */
public interface ConfigClientHost {
    /** Side: server | Area: config | Rust: {@code fn set_setting( &mut self, key: SettingKey, value: SettingValue, ) -> Result<bool, SettingAccessError>;} */
    Object set_setting(Object... args);

    /** Side: client | Area: config | Rust: {@code fn translate(&self, key: &str) -> Option<String>;} */
    Object translate(Object... args);

    /** Side: client | Area: config | Rust: {@code fn set_translations(&self, code: &str, entries: Vec<(String, String)>) -> Option<usize>;} */
    Object set_translations(Object... args);

    /** Side: client | Area: config | Rust: {@code fn clear_translations(&self);} */
    Object clear_translations(Object... args);
}
