package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemsHost do Sunrise (espelho DUSH).
 * Side: both. Registered enchantments (`Registries.ENCHANTMENT`) in registry order, with `max_level` (`Enchantment.getMaxLevel`), selection `weight`, `anvil_cost` (the base anvil fee per enchantment lev
 * Metodo: enchantments  |  assinatura: fn enchantments(&self) -> Vec<EnchantmentInfo>;
 */
@SideAnnotation(Side.BOTH)
public interface ItemsHost extends Host {
    // enchantments fn enchantments(&self) -> Vec<EnchantmentInfo>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}