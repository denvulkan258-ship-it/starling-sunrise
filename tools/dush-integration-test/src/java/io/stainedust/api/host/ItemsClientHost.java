package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemsClientHost do Sunrise (espelho DUSH).
 * Side: client. The creative search tab's final display order, for ranking stacks in inventory sorters. This requests the same catalog as the creative screen (using the player's permission and Operator 
 * Metodo: creative_search_items  |  assinatura: fn creative_search_items(&mut self) -> Vec<ItemStack>;
 */
@SideAnnotation(Side.CLIENT)
public interface ItemsClientHost extends Host {
    // creative_search_items fn creative_search_items(&mut self) -> Vec<ItemStack>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}