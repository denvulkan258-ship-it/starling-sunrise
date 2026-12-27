package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob entered love mode after player interaction. `player` is the feeder when known.
 */
@SideAnnotation(Side.SERVER)
public interface EntityEnterLoveMode {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityEnterLoveMode(java.lang.Integer entity, java.lang.String kind, java.util.Optional<java.math.BigInteger> player, CallbackInfo ci);
}