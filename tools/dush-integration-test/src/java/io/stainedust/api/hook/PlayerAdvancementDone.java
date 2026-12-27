package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player completed an advancement, after progress was recorded.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerAdvancementDone {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerAdvancementDone(java.math.BigInteger player, java.lang.String name, java.lang.String advancement, CallbackInfo ci);
}