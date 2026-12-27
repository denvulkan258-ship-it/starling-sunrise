package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RecipesHost do Sunrise (espelho DUSH).
 * Side: both. Published asset/data read: available in Setup, Reloading and World. The recipes of registered recipe type `kind` (`minecraft:crafting`, `mymod:crusher`), vanilla's types and mods' own alik
 * Metodo: recipes_of_type  |  assinatura: fn recipes_of_type(&self, kind: &str) -> Arc<[Recipe]>;
 */
@SideAnnotation(Side.BOTH)
public interface RecipesHost extends Host {
    // recipes_of_type fn recipes_of_type(&self, kind: &str) -> Arc<[Recipe]>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}