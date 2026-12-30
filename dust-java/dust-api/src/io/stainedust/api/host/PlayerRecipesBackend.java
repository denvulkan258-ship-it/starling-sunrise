package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerRecipesBackend (3 methods).
 */
public interface PlayerRecipesBackend {
    /** Side: server | Area: player_recipes | Rust: {@code fn player_recipe_book_settings( &self, player: PlayerRef, book: &RecipeBookTypeKey, ) -> Option<RecipeBookSettings>;} */
    Object player_recipe_book_settings(Object... args);

    /** Side: server | Area: player_recipes | Rust: {@code fn player_has_discovered_recipe(&self, player: PlayerRef, recipe: &str) -> Option<bool>;} */
    Object player_has_discovered_recipe(Object... args);

    /** Side: server | Area: player_recipes | Rust: {@code fn player_visit_discovered_recipes( &self, player: PlayerRef, visit: &mut dyn FnMut(&str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object player_visit_discovered_recipes(Object... args);
}
