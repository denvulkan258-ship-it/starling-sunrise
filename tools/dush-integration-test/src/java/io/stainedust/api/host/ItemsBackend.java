package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemsBackend do Sunrise (espelho DUSH).
 * Side: both. Normalize a creative membership key against the game's item prototypes.
 * Metodo: creative_stack_key  |  assinatura: fn creative_stack_key(&self, stack: &ItemStack) -> Option<ItemStack>;
 */
@SideAnnotation(Side.BOTH)
public interface ItemsBackend extends Host {
    // creative_stack_key fn creative_stack_key(&self, stack: &ItemStack) -> Option<ItemStack>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}