package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerRecipesBackendMut (3 methods).
 */
public interface PlayerRecipesBackendMut {
    /** Side: server | Area: player_recipes | Rust: {@code fn player_set_recipe_book_settings( &mut self, player: PlayerRef, book: &RecipeBookTypeKey, settings: RecipeBookSettings, ) -> bool;} */
    Object player_set_recipe_book_settings(Object... args);

    /** Side: server | Area: player_recipes | Rust: {@code fn player_award_recipes(&mut self, player: PlayerRef, recipes: &[&str]) -> Option<i32>;} */
    Object player_award_recipes(Object... args);

    /** Side: server | Area: player_recipes | Rust: {@code fn player_reset_recipes(&mut self, player: PlayerRef, recipes: &[&str]) -> Option<i32>;} */
    Object player_reset_recipes(Object... args);
}
