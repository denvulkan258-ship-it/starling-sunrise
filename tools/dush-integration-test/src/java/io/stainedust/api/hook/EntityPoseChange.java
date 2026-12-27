package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest player's synchronized pose changed from `from` to `to`.
 */
@SideAnnotation(Side.SERVER)
public interface EntityPoseChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityPoseChange(java.math.BigInteger player, java.lang.String name, java.lang.String from, java.lang.String to, CallbackInfo ci);
}