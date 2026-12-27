package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player enchanted `item` at an enchanting table (`EnchantmentMenu.clickMenuButton`): `enchantments` are the ones it was given, in order, as (id, level). `item` is the enchanted stack (an enchanted book for a book). Fires after the levels are paid, before `enchant_item`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerEnchantItem {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerEnchantItem(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Object item, java.lang.Object enchantments, CallbackInfo ci);
}