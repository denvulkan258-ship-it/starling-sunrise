package io.stainedust.api.host;

/**
 * Sunrise host area interface: ConfigServerHost (15 methods).
 */
public interface ConfigServerHost {
    /** Side: server | Area: config | Rust: {@code fn set_setting( &mut self, key: SettingKey, value: SettingValue, ) -> Result<bool, SettingAccessError>;} */
    Object set_setting(Object... args);

    /** Side: server | Area: config | Rust: {@code fn game_tests_enabled(&self) -> bool;} */
    Object game_tests_enabled(Object... args);

    /** Side: server | Area: config | Rust: {@code fn tick_stats(&self) -> (f32, f64);} */
    Object tick_stats(Object... args);

    /** Side: server | Area: config | Rust: {@code fn visit_tick_times( &self, visit: &mut dyn FnMut(u64) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;} */
    Object visit_tick_times(Object... args);

    /** Side: server | Area: config | Rust: {@code fn server_view_distance(&self) -> Option<i32>;} */
    Object server_view_distance(Object... args);

    /** Side: server | Area: config | Rust: {@code fn server_simulation_distance(&self) -> Option<i32>;} */
    Object server_simulation_distance(Object... args);

    /** Side: server | Area: config | Rust: {@code fn server_is_published(&self) -> bool;} */
    Object server_is_published(Object... args);

    /** Side: server | Area: config | Rust: {@code fn server_set_view_distance(&mut self, distance: i32) -> bool;} */
    Object server_set_view_distance(Object... args);

    /** Side: server | Area: config | Rust: {@code fn server_set_simulation_distance(&mut self, distance: i32) -> bool;} */
    Object server_set_simulation_distance(Object... args);

    /** Side: server | Area: config | Rust: {@code fn set_tick_rate(&mut self, rate: f32) -> bool;} */
    Object set_tick_rate(Object... args);

    /** Side: server | Area: config | Rust: {@code fn tick_rate_is_frozen(&self) -> Option<bool>;} */
    Object tick_rate_is_frozen(Object... args);

    /** Side: server | Area: config | Rust: {@code fn world_dir(&self) -> Option<PathBuf>;} */
    Object world_dir(Object... args);

    /** Side: server | Area: config | Rust: {@code fn visit_game_rules( &self, visit: &mut dyn FnMut(&str, GameRuleValue) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;} */
    Object visit_game_rules(Object... args);

    /** Side: server | Area: config | Rust: {@code fn game_rule(&self, id: &str) -> Result<GameRuleValue, GameRuleReadError>;} */
    Object game_rule(Object... args);

    /** Side: server | Area: config | Rust: {@code fn reload_resources(&self) -> &dyn ServerReloadResources;} */
    Object reload_resources(Object... args);
}
