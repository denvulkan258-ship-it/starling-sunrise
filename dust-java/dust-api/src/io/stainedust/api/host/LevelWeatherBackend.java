package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelWeatherBackend (4 methods).
 */
public interface LevelWeatherBackend {
    /** Side: both | Area: level_weather | Rust: {@code fn level_weather(&self, level: LevelRef) -> Option<(f32, f32)>;} */
    Object level_weather(Object... args);

    /** Side: server | Area: level_weather | Rust: {@code fn level_is_raining(&self, level: LevelRef) -> Option<bool>;} */
    Object level_is_raining(Object... args);

    /** Side: both | Area: level_weather | Rust: {@code fn level_is_raining_at(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;} */
    Object level_is_raining_at(Object... args);

    /** Side: server | Area: level_weather | Rust: {@code fn level_is_thundering(&self, level: LevelRef) -> Option<bool>;} */
    Object level_is_thundering(Object... args);
}
