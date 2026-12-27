package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server applied `velocity` to a player, when syncing changed motion to that player's client.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerVelocity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerVelocity(java.math.BigInteger player, java.lang.String name, java.lang.Object velocity, CallbackInfo ci);
}