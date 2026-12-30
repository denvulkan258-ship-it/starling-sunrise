package io.stainedust.api.host;

/**
 * Sunrise host area interface: RecipePropertiesHost (1 methods).
 */
public interface RecipePropertiesHost {
    /** Side: both | Area: recipe_properties | Rust: {@code fn mod_recipe_property_contains(&self, set: &str, item: ItemKey) -> bool;} */
    Object mod_recipe_property_contains(Object... args);
}
