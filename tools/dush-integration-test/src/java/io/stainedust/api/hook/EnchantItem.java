package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player applied an enchantment at `pos`; `item` is the finished item and `levels` the levels charged. The player's state is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface EnchantItem {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void enchantItem(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Object item, java.lang.Integer levels, CallbackInfo ci);
}