package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server guest's block-breaking animation changed to `progress` at `pos` (0 through 9).
 */
@SideAnnotation(Side.SERVER)
public interface BlockBreakProgressUpdate {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockBreakProgressUpdate(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Integer progress, CallbackInfo ci);
}