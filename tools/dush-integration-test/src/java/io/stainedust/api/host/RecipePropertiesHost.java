package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RecipePropertiesHost do Sunrise (espelho DUSH).
 * Side: both. Whether a mod-created recipe property set accepts an item ID. Unknown sets/items and vanilla keys return false. The server uses its current load, and clients use the server's last synchron
 * Metodo: mod_recipe_property_contains  |  assinatura: fn mod_recipe_property_contains(&self, set: &str, item: ItemKey) -> bool;
 */
@SideAnnotation(Side.BOTH)
public interface RecipePropertiesHost extends Host {
    // mod_recipe_property_contains fn mod_recipe_property_contains(&self, set: &str, item: ItemKey) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}