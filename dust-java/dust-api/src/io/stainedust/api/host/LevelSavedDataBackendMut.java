package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelSavedDataBackendMut (3 methods).
 */
public interface LevelSavedDataBackendMut {
    /** Side: server | Area: level_saved_data | Rust: {@code fn level_set_respawn_data( &mut self, level: LevelRef, pos: [i32; 3], yaw: f32, pitch: f32, ) -> bool;} */
    Object level_set_respawn_data(Object... args);

    /** Side: server | Area: level_saved_data | Rust: {@code fn level_set_map_data(&mut self, level: LevelRef, id: i32, colors: &[u8]) -> bool;} */
    Object level_set_map_data(Object... args);

    /** Side: server | Area: level_saved_data | Rust: {@code fn level_request_save(&mut self, level: LevelRef) -> bool;} */
    Object level_request_save(Object... args);
}
