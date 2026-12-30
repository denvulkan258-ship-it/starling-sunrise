package io.stainedust.api.host;

/**
 * Sunrise host area interface: RecipesBackend (2 methods).
 */
public interface RecipesBackend {
    /** Side: both | Area: recipes | Rust: {@code fn recipe_ingredient_item_keys( &self, ingredient: &Ingredient, ) -> Result<Arc<[ItemKey]>, IngredientKeysError>;} */
    Object recipe_ingredient_item_keys(Object... args);

    /** Side: both | Area: recipes | Rust: {@code fn recipe_ingredient_test(&self, ingredient: &Ingredient, stack: &ItemStack) -> bool;} */
    Object recipe_ingredient_test(Object... args);
}
