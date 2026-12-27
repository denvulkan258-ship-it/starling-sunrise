package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A non-persistent leaf block at distance 7 is about to decay at `pos`. Set `cancel` to keep it. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface LeavesDecay {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void leavesDecay(java.lang.Object dimension, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}