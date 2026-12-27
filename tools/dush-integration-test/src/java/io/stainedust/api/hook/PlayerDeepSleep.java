package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player has slept for 100 ticks in a bed and now counts as deeply asleep for the night-skip check.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerDeepSleep {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerDeepSleep(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}