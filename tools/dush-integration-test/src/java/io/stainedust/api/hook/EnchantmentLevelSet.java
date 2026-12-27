package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An enchanting table at `pos` drew the level of one offer (`EnchantmentMenu.slotsChanged`, after `getEnchantmentCost`): `offer` holds the server player whose table it is, the row (0 to 2), the power (bookshelves counted), the item and the level the row keeps. A draw below `row + 1` is already cleared to 0 (no offer) when the hook is asked, as NeoForge clears it before `EnchantmentLevelSetEvent`. Change `level` to change the offer: the row's cost is `level` as left, and 0 or less offers nothing. Asked for each row in order, before `prepare_item_enchant`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface EnchantmentLevelSet {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void enchantmentLevelSet(java.lang.Object pos, java.lang.Object offer, java.lang.Integer level, CallbackInfo ci);
}