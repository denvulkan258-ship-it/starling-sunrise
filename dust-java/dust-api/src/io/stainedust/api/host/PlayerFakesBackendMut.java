package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerFakesBackendMut (3 methods).
 */
public interface PlayerFakesBackendMut {
    /** Side: server | Area: player_fakes | Rust: {@code fn player_perform_action( &mut self, player: PlayerRef, action: PlayerAction, ) -> Result<ActionOutcome, ActionRefused>;} */
    Object player_perform_action(Object... args);

    /** Side: server | Area: player_fakes | Rust: {@code fn player_perform_action_scoped( &mut self, player: PlayerRef, action: PlayerAction, setup: PlayerActionSetup, ) -> Result<ScopedActionResult, ActionRefused>;} */
    Object player_perform_action_scoped(Object... args);

    /** Side: server | Area: player_fakes | Rust: {@code fn player_remove_fake(&mut self, player: PlayerRef) -> bool;} */
    Object player_remove_fake(Object... args);
}
