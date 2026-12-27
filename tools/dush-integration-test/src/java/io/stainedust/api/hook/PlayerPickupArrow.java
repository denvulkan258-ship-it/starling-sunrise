package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player picked up an arrow after it was removed and its pickup was applied. `item` is the arrow's pickup item id. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerPickupArrow {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerPickupArrow(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, java.lang.String item, CallbackInfo ci);
}