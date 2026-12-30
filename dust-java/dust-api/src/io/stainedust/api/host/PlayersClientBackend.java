package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayersClientBackend (3 methods).
 */
public interface PlayersClientBackend {
    /** Side: client | Area: players | Rust: {@code fn player_synced_recipe_book_settings( &self, player: PlayerRef, book: &RecipeBookTypeKey, ) -> Option<RecipeBookSettings>;} */
    Object player_synced_recipe_book_settings(Object... args);

    /** Side: client | Area: players | Rust: {@code fn player_block_breaking(&self, player: PlayerRef) -> Option<BlockBreakingState>;} */
    Object player_block_breaking(Object... args);

    /** Side: client | Area: players | Rust: {@code fn player_ambient_mood(&self, player: PlayerRef) -> Option<f32>;} */
    Object player_ambient_mood(Object... args);
}
