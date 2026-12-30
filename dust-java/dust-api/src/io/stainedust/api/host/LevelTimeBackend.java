package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTimeBackend (6 methods).
 */
public interface LevelTimeBackend {
    /** Side: client | Area: level_time | Rust: {@code fn level_tick_rate(&self, level: LevelRef) -> Result<Option<f32>, LevelReadError>;} */
    Object level_tick_rate(Object... args);

    /** Side: both | Area: level_time | Rust: {@code fn level_game_time(&self, level: LevelRef) -> Option<i64>;} */
    Object level_game_time(Object... args);

    /** Side: both | Area: level_time | Rust: {@code fn level_day_time(&self, level: LevelRef) -> Option<i64>;} */
    Object level_day_time(Object... args);

    /** Side: server | Area: level_time | Rust: {@code fn level_clock_time(&self, level: LevelRef) -> Option<i64>;} */
    Object level_clock_time(Object... args);

    /** Side: server | Area: level_time | Rust: {@code fn level_clock_marker_time(&self, level: LevelRef, marker: &Identifier) -> Option<i64>;} */
    Object level_clock_marker_time(Object... args);

    /** Side: server | Area: level_time | Rust: {@code fn level_clock(&self, level: LevelRef) -> Option<WorldClockRef>;} */
    Object level_clock(Object... args);
}
