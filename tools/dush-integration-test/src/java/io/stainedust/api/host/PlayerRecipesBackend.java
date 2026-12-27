package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerRecipesBackend do Sunrise (espelho DUSH).
 * Side: server. Read one registered custom book's authoritative flags. A fresh book returns the default pair; an unavailable player or unregistered key returns None. This never reads a vanilla ordinal o
 * Metodo: player_recipe_book_settings  |  assinatura: fn player_recipe_book_settings( &self, player: PlayerRef, book: &RecipeBookTypeKey, ) -> Option<RecipeBookSettings>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRecipesBackend extends Host {
    // player_recipe_book_settings fn player_recipe_book_settings( &self, player: PlayerRef, book: &RecipeBookTypeKey, ) -> Option<RecipeBookSettings>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}