package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerFakesBackend (1 methods).
 */
public interface PlayerFakesBackend {
    /** Side: server | Area: player_fakes | Rust: {@code fn player_is_fake(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_is_fake(Object... args);
}
