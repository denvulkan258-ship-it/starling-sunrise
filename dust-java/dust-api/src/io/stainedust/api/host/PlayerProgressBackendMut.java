package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerProgressBackendMut (9 methods).
 */
public interface PlayerProgressBackendMut {
    /** Side: server | Area: player_progress | Rust: {@code fn player_award_advancement( &mut self, player: PlayerRef, id: &Identifier, criterion: Option<&str>, ) -> Result<bool, AdvancementError>;} */
    Object player_award_advancement(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_revoke_advancement( &mut self, player: PlayerRef, id: &Identifier, criterion: Option<&str>, ) -> Result<bool, AdvancementError>;} */
    Object player_revoke_advancement(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_trigger_criterion( &mut self, player: PlayerRef, trigger: &Identifier, test: &mut dyn CriterionTest, ) -> Result<(), TriggerCriterionError>;} */
    Object player_trigger_criterion(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_trigger_block_use( &mut self, player: PlayerRef, pos: [i32; 3], ) -> Result<(), TriggerCriterionError>;} */
    Object player_trigger_block_use(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_trigger_item_used_on_block( &mut self, player: PlayerRef, pos: [i32; 3], original: &ItemStack, ) -> Result<(), TriggerCriterionError>;} */
    Object player_trigger_item_used_on_block(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_trigger_consume_item( &mut self, player: PlayerRef, stack: &ItemStack, ) -> Result<(), TriggerCriterionError>;} */
    Object player_trigger_consume_item(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_award_stat( &mut self, player: PlayerRef, stat_type: StatType, key: &str, amount: i32, ) -> bool;} */
    Object player_award_stat(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_reset_stat(&mut self, player: PlayerRef, stat_type: StatType, key: &str) -> bool;} */
    Object player_reset_stat(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_set_statistics(&mut self, player: PlayerRef, snapshot: &str) -> bool;} */
    Object player_set_statistics(Object... args);
}
