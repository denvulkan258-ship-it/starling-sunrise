package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayersClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Request a new pair for the local player's negotiated book. True means queued, not accepted; only an authoritative reply changes saved state.
 * Metodo: player_request_recipe_book_settings  |  assinatura: fn player_request_recipe_book_settings( &mut self, player: PlayerRef, book: &RecipeBookTypeKey, settings: RecipeBookSettings, ) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface PlayersClientBackendMut extends Host {
    // player_request_recipe_book_settings fn player_request_recipe_book_settings( &mut self, player: PlayerRef, book: &RecipeBookTypeKey, settings: RecipeBookSettings, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}