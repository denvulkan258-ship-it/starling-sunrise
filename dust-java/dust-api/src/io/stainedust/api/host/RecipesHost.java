package io.stainedust.api.host;

/**
 * Sunrise host area interface: RecipesHost (5 methods).
 */
public interface RecipesHost {
    /** Side: both | Area: recipes | Rust: {@code fn recipes_of_type(&self, kind: &str) -> Arc<[Recipe]>;} */
    Object recipes_of_type(Object... args);

    /** Side: both | Area: recipes | Rust: {@code fn recipe_ingredient(&self, json: &str) -> Result<Option<Ingredient>, RecipeJsonError>;} */
    Object recipe_ingredient(Object... args);

    /** Side: both | Area: recipes | Rust: {@code fn recipe_result(&self, json: &str) -> Result<Option<ItemStack>, RecipeJsonError>;} */
    Object recipe_result(Object... args);

    /** Side: both | Area: recipes | Rust: {@code fn known_recipes(&mut self) -> Arc<[i32]>;} */
    Object known_recipes(Object... args);

    /** Side: both | Area: recipes | Rust: {@code fn recipe_book_category(&mut self, kind: &str) -> Option<RecipeBookCategory>;} */
    Object recipe_book_category(Object... args);
}
