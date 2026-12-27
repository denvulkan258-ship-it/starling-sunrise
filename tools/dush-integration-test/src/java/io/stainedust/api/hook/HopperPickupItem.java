package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A hopper at `pos` is about to pick up `count` of `item`. Set `cancel` to leave the dropped stack in the world. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface HopperPickupItem {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void hopperPickupItem(java.lang.Object dimension, java.lang.Object pos, java.lang.String item, java.lang.Integer count, java.lang.Boolean cancel, CallbackInfo ci);
}