package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest's arm swing was handled by the server. `hand` is `mainhand`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerArmSwing {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerArmSwing(java.math.BigInteger player, java.lang.String name, java.lang.String hand, CallbackInfo ci);
}