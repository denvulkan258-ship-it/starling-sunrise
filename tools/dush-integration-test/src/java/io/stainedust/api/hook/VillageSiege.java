package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A village siege found a spawn position on the server. Set `canceled` to stop the siege. There is one siege per dimension.
 */
@SideAnnotation(Side.SERVER)
public interface VillageSiege {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void villageSiege(java.lang.String dimension, java.math.BigInteger player, java.lang.Object attemptedpos, java.lang.Boolean canceled, CallbackInfo ci);
}