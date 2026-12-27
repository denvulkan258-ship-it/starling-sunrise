package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerRecipesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Set a registered custom book's authoritative pair. Inside a transaction the write is rolled back on abort; the outermost commit synchronizes and notifies only the final changed pair for 
 * Metodo: player_set_recipe_book_settings  |  assinatura: fn player_set_recipe_book_settings( &mut self, player: PlayerRef, book: &RecipeBookTypeKey, settings: RecipeBookSettings, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRecipesBackendMut extends Host {
    // player_set_recipe_book_settings fn player_set_recipe_book_settings( &mut self, player: PlayerRef, book: &RecipeBookTypeKey, settings: RecipeBookSettings, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}