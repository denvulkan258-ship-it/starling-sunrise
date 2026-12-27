package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientRenderClientHost do Sunrise (espelho DUSH).
 * Side: client. `ItemStackRenderState.usesBlockLight` of `stack`'s model resolved for `context` (`ItemModelResolver.updateForTopItem`, no owner or level): whether the model is lit as a block is, from th
 * Metodo: item_uses_block_light  |  assinatura: fn item_uses_block_light(&self, stack: &ItemStack, context: ItemDisplayContext) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientRenderClientHost extends Host {
    // item_uses_block_light fn item_uses_block_light(&self, stack: &ItemStack, context: ItemDisplayContext) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}