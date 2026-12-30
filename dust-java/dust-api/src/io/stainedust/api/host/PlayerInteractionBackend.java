package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerInteractionBackend (7 methods).
 */
public interface PlayerInteractionBackend {
    /** Side: both | Area: player_interaction | Rust: {@code fn player_attack_strength_scale(&self, player: PlayerRef, partial: f32) -> Option<f32>;} */
    Object player_attack_strength_scale(Object... args);

    /** Side: both | Area: player_interaction | Rust: {@code fn player_current_item_attack_strength_delay(&self, player: PlayerRef) -> Option<f32>;} */
    Object player_current_item_attack_strength_delay(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_attack_strength_ticker(&self, player: PlayerRef) -> Option<i32>;} */
    Object player_attack_strength_ticker(Object... args);

    /** Side: both | Area: player_interaction | Rust: {@code fn player_may_use_item_at( &self, player: PlayerRef, pos: [i32; 3], face: BlockFace, stack: &ItemStack, ) -> Option<bool>;} */
    Object player_may_use_item_at(Object... args);

    /** Side: both | Area: player_interaction | Rust: {@code fn player_clone_item_stack( &self, player: PlayerRef, level: LevelRef, pos: [i32; 3], include_data: bool, ) -> Option<ItemStack>;} */
    Object player_clone_item_stack(Object... args);

    /** Side: server | Area: player_interaction | Rust: {@code fn player_can_harm(&self, player: PlayerRef, other: PlayerRef) -> Option<bool>;} */
    Object player_can_harm(Object... args);

    /** Side: both | Area: player_interaction | Rust: {@code fn player_within_entity_reach( &self, player: PlayerRef, entity: EntityRef, reach: EntityReach, ) -> Option<bool>;} */
    Object player_within_entity_reach(Object... args);
}
