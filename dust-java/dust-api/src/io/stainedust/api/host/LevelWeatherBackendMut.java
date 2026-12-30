package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelWeatherBackendMut (3 methods).
 */
public interface LevelWeatherBackendMut {
    /** Side: server | Area: level_weather | Rust: {@code fn level_set_weather( &mut self, level: LevelRef, clear_ticks: i32, weather_ticks: i32, raining: bool, thundering: bool, ) -> bool;} */
    Object level_set_weather(Object... args);

    /** Side: server | Area: level_weather | Rust: {@code fn level_set_weather_levels(&mut self, level: LevelRef, rain: f32, thunder: f32) -> bool;} */
    Object level_set_weather_levels(Object... args);

    /** Side: server | Area: level_weather | Rust: {@code fn level_lightning_target(&mut self, level: LevelRef, pos: [i32; 3]) -> Option<[i32; 3]>; /// Side: server. /// Strikes lightning at `at`, as summoning a `minecraft:lightning_bolt` /// does: it sets fire, hurts and converts what it hits (a pig to a /// zombified piglin...) and every player hears the thunder. With /// `visual_only` it only flashes and sounds (`setVisualOnly`). The /// `lightning_strike` hook hears it first with the cause `mod` and may /// cancel it. False for a chunk that isn't loaded or a canceled strike. fn level_strike_lightning(&mut self, level: LevelRef, at: [f64; 3], visual_only: bool) -> bool;} */
    Object level_lightning_target(Object... args);
}
