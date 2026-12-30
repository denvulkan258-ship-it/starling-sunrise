package io.stainedust.api.host;

/**
 * Sunrise host area interface: RecipesClientHost (10 methods).
 */
public interface RecipesClientHost {
    /** Side: client | Area: recipes | Rust: {@code fn panel_items(&mut self, mod_id: &str, items: Vec<Stack>);} */
    Object panel_items(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn panel_style(&mut self, mod_id: &str, style: PanelStyle);} */
    Object panel_style(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn panel_search(&mut self, mod_id: &str, text: &str);} */
    Object panel_search(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn panel_recipes(&mut self, mod_id: &str, page: Option<RecipePage>);} */
    Object panel_recipes(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn recipe_book(&self) -> Option<RecipeBookView>;} */
    Object recipe_book(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn place_recipe(&mut self, book_id: i32, all: bool) -> Result<(), String>;} */
    Object place_recipe(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn transfer_recipe(&mut self, book_id: i32);} */
    Object transfer_recipe(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn transfer_recipe_id(&mut self, recipe: &str, max: bool);} */
    Object transfer_recipe_id(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn transfer_recipe_check(&mut self, recipe: &str) -> Option<RecipeTransferCheck>;} */
    Object transfer_recipe_check(Object... args);

    /** Side: client | Area: recipes | Rust: {@code fn recipe_book_ids(&mut self, recipe_id: &str) -> Arc<[i32]>;} */
    Object recipe_book_ids(Object... args);
}
