package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerProgressBackend (3 methods).
 */
public interface PlayerProgressBackend {
    /** Side: server | Area: player_progress | Rust: {@code fn player_stat(&self, player: PlayerRef, stat_type: StatType, key: &str) -> Option<i32>;} */
    Object player_stat(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_statistics(&self, player: PlayerRef) -> Option<String>;} */
    Object player_statistics(Object... args);

    /** Side: server | Area: player_progress | Rust: {@code fn player_advancement_progress( &self, player: PlayerRef, id: &Identifier, ) -> Option<AdvancementProgress>;} */
    Object player_advancement_progress(Object... args);
}
