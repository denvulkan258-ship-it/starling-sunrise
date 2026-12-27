package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player used a firework rocket to boost while gliding, after the rocket was launched and consumed. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerElytraBoost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerElytraBoost(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}