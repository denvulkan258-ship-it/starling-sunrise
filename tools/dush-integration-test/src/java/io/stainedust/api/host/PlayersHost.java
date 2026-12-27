package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayersHost do Sunrise (espelho DUSH).
 * Side: both. `ItemCooldowns.getCooldownGroup(stack)`: the group `stack`'s cooldown is filed under, the group its `use_cooldown` component names (its own, else its item's default), else its item id.
 * Metodo: item_cooldown_group  |  assinatura: fn item_cooldown_group(&self, stack: &ItemStack) -> String;
 */
@SideAnnotation(Side.BOTH)
public interface PlayersHost extends Host {
    // item_cooldown_group fn item_cooldown_group(&self, stack: &ItemStack) -> String;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}