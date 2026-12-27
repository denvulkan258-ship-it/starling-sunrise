package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player selected trade `index` from `villager` in the trading menu.
 */
@SideAnnotation(Side.SERVER)
public interface TradeSelect {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void tradeSelect(java.math.BigInteger player, java.lang.String name, java.util.Optional<java.lang.Integer> villager, java.lang.Object index, CallbackInfo ci);
}