package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RecipesBackend do Sunrise (espelho DUSH).
 * Side: both. Exact load-time membership for component-independent ingredients. Custom/component predicates anywhere in the tree are NotEnumerable.
 * Metodo: recipe_ingredient_item_keys  |  assinatura: fn recipe_ingredient_item_keys( &self, ingredient: &Ingredient, ) -> Result<Arc<[ItemKey]>, IngredientKeysError>;
 */
@SideAnnotation(Side.BOTH)
public interface RecipesBackend extends Host {
    // recipe_ingredient_item_keys fn recipe_ingredient_item_keys( &self, ingredient: &Ingredient, ) -> Result<Arc<[ItemKey]>, IngredientKeysError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}