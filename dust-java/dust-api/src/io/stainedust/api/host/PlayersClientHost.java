package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayersClientHost (5 methods).
 */
public interface PlayersClientHost {
    /** Side: client | Area: players | Rust: {@code fn start_local_player_gliding(&mut self) -> bool;} */
    Object start_local_player_gliding(Object... args);

    /** Side: client | Area: players | Rust: {@code fn select_hotbar_slot(&mut self, slot: u8) -> Result<(), HotbarSlotError>;} */
    Object select_hotbar_slot(Object... args);

    /** Side: client | Area: players | Rust: {@code fn set_collision_exclusions( &mut self, boxes: &[[f64; 6]], ) -> Result<(), CollisionExclusionsError>;} */
    Object set_collision_exclusions(Object... args);

    /** Side: server | Area: players | Rust: {@code fn cross_passage(&mut self, passage: PassageId) -> Result<(), PassageCrossError>;} */
    Object cross_passage(Object... args);

    /** Side: client | Area: players | Rust: {@code fn last_passage_refusal(&self) -> Option<(PassageId, PassageCrossRefusal)>;} */
    Object last_passage_refusal(Object... args);
}
