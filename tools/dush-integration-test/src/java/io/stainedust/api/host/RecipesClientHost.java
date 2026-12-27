package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RecipesClientHost do Sunrise (espelho DUSH).
 * Side: client. Shows the panel beside container screens with these items (at most 8192), as the game's own slots in pages, with a search box; the player's clicks, searches and keys over items, and item
 * Metodo: panel_items  |  assinatura: fn panel_items(&mut self, mod_id: &str, items: Vec<Stack>);
 */
@SideAnnotation(Side.CLIENT)
public interface RecipesClientHost extends Host {
    // panel_items fn panel_items(&mut self, mod_id: &str, items: Vec<Stack>);
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}