package io.stainedust.api.host;

/**
 * Sunrise host area interface: ConfigHost (15 methods).
 */
public interface ConfigHost {
    /** Side: server | Area: config | Rust: {@code fn dist(&self) -> Dist;} */
    Object dist(Object... args);

    /** Side: server | Area: config | Rust: {@code fn game_version(&self) -> &'static str;} */
    Object game_version(Object... args);

    /** Side: server | Area: config | Rust: {@code fn server_data_version(&self) -> i32;} */
    Object server_data_version(Object... args);

    /** Side: server | Area: config | Rust: {@code fn sunrise_version(&self) -> &'static str;} */
    Object sunrise_version(Object... args);

    /** Side: both | Area: config | Rust: {@code fn on(&self, mod_id: &str) -> bool;} */
    Object on(Object... args);

    /** Side: both | Area: config | Rust: {@code fn config_dir(&self) -> &std::path::Path;} */
    Object config_dir(Object... args);

    /** Side: both | Area: config | Rust: {@code fn dimension(&self) -> &'static str;} */
    Object dimension(Object... args);

    /** Side: both | Area: config | Rust: {@code fn server_has_time(&self) -> bool;} */
    Object server_has_time(Object... args);

    /** Side: both | Area: config | Rust: {@code fn instance_dir(&self) -> PathBuf;} */
    Object instance_dir(Object... args);

    /** Side: both | Area: config | Rust: {@code fn setting(&self, key: SettingKey) -> Result<SettingValue, SettingAccessError>;} */
    Object setting(Object... args);

    /** Side: both | Area: config | Rust: {@code fn setting_bool(&self, key: SettingKey) -> Result<bool, SettingAccessError>;} */
    Object setting_bool(Object... args);

    /** Side: both | Area: config | Rust: {@code fn setting_choice(&self, key: SettingKey) -> Result<u32, SettingAccessError>;} */
    Object setting_choice(Object... args);

    /** Side: both | Area: config | Rust: {@code fn setting_f64(&self, key: SettingKey) -> Result<f64, SettingAccessError>;} */
    Object setting_f64(Object... args);

    /** Side: both | Area: config | Rust: {@code fn setting_color(&self, key: SettingKey) -> Result<u32, SettingAccessError>;} */
    Object setting_color(Object... args);

    /** Side: both | Area: config | Rust: {@code fn mods(&self) -> LoadedMods;} */
    Object mods(Object... args);
}
