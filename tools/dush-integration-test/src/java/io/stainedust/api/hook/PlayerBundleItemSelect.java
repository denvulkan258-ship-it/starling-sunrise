package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player selected a bundle item in `slot` at `index`. The guest's state is not swapped in during packet handling.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerBundleItemSelect {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerBundleItemSelect(java.math.BigInteger player, java.lang.String name, java.lang.Integer slot, java.lang.Integer index, CallbackInfo ci);
}