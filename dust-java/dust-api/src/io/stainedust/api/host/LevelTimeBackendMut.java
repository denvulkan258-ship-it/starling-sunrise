package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTimeBackendMut (4 methods).
 */
public interface LevelTimeBackendMut {
    /** Side: server | Area: level_time | Rust: {@code fn level_set_clock_time(&mut self, level: LevelRef, time: i64) -> bool;} */
    Object level_set_clock_time(Object... args);

    /** Side: server | Area: level_time | Rust: {@code fn world_clock_set_total_ticks(&mut self, clock: WorldClockRef, ticks: i64) -> bool;} */
    Object world_clock_set_total_ticks(Object... args);

    /** Side: server | Area: level_time | Rust: {@code fn world_clock_set_rate(&mut self, clock: WorldClockRef, rate: f32) -> bool;} */
    Object world_clock_set_rate(Object... args);

    /** Side: server | Area: level_time | Rust: {@code fn world_clock_set_paused(&mut self, clock: WorldClockRef, paused: bool) -> bool;} */
    Object world_clock_set_paused(Object... args);
}
