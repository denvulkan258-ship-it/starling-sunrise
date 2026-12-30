package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerWorldClientBackendMut (1 methods).
 */
public interface PlayerWorldClientBackendMut {
    /** Side: client | Area: player_world | Rust: {@code fn player_set_body_yaw(&mut self, player: PlayerRef, yaw: f32) -> Result<bool, LevelWriteError>; }} */
    Object player_set_body_yaw(Object... args);
}
