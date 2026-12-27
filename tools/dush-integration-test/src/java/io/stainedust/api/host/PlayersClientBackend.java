package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayersClientBackend do Sunrise (espelho DUSH).
 * Side: client. The local player's last authoritative custom-book pair. None before negotiation, while resynchronizing, or for a nonlocal/stale handle.
 * Metodo: player_synced_recipe_book_settings  |  assinatura: fn player_synced_recipe_book_settings( &self, player: PlayerRef, book: &RecipeBookTypeKey, ) -> Option<RecipeBookSettings>;
 */
@SideAnnotation(Side.CLIENT)
public interface PlayersClientBackend extends Host {
    // player_synced_recipe_book_settings fn player_synced_recipe_book_settings( &self, player: PlayerRef, book: &RecipeBookTypeKey, ) -> Option<RecipeBookSettings>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}