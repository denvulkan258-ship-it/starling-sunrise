package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerInteractionBackendMut (10 methods).
 */
public interface PlayerInteractionBackendMut {
    /** Side: server | Area: player_interaction | Rust: {@code fn player_set_attack_strength_ticker(&mut self, player: PlayerRef, ticks: i32) -> bool;} */
    Object player_set_attack_strength_ticker(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_attack( &mut self, player: PlayerRef, target: EntityRef, ) -> Result<bool, AttackRefused>;} */
    Object player_attack(Object... args);

    /** Side: both | Area: player_interaction | Rust: {@code fn player_destroy_progress( &mut self, player: PlayerRef, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> Option<f32>;} */
    Object player_destroy_progress(Object... args);

    /** Side: both | Area: player_interaction | Rust: {@code fn player_has_correct_tool_for_drops( &mut self, player: PlayerRef, level: LevelRef, pos: [i32; 3], state: BlockState, ) -> Option<bool>;} */
    Object player_has_correct_tool_for_drops(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_destroy_block( &mut self, player: PlayerRef, pos: [i32; 3], into_inventory: bool, ) -> bool;} */
    Object player_destroy_block(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_break_canceled(&mut self, player: PlayerRef, pos: [i32; 3]) -> Option<bool>;} */
    Object player_break_canceled(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_place_canceled( &mut self, player: PlayerRef, pos: [i32; 3], face: BlockFace, state: BlockState, ) -> Option<bool>;} */
    Object player_place_canceled(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_ack_block_changes( &mut self, player: PlayerRef, sequence: i32, ) -> Result<(), PlayerWorldRefusal>;} */
    Object player_ack_block_changes(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_show_block( &mut self, player: PlayerRef, pos: [i32; 3], state: BlockState, ) -> Result<(), PlayerWorldRefusal>;} */
    Object player_show_block(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_place_block( &mut self, player: PlayerRef, level: LevelRef, pos: [i32; 3], state: BlockState, face: BlockFace, update_neighbour_shapes: bool, ) -> Result<(), PlayerWorldRefusal>;} */
    Object player_place_block(Object... args);
}
