package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayersClientBackendMut (2 methods).
 */
public interface PlayersClientBackendMut {
    /** Side: client | Area: players | Rust: {@code fn player_request_recipe_book_settings( &mut self, player: PlayerRef, book: &RecipeBookTypeKey, settings: RecipeBookSettings, ) -> bool;} */
    Object player_request_recipe_book_settings(Object... args);

    /** Side: client | Area: players | Rust: {@code fn player_give_creative( &mut self, player: PlayerRef, stack: &ItemStack, ) -> Result<Option<ItemStack>, CreativeGiveError>;} */
    Object player_give_creative(Object... args);
}
