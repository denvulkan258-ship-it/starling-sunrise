package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's shield was disabled by a blocked melee hit. The shield cooldown is set immediately after this call. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerShieldDisable {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerShieldDisable(java.math.BigInteger player, java.lang.String name, java.lang.Integer ticks, CallbackInfo ci);
}