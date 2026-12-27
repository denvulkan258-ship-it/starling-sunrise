package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's XP orb pickup cooldown changed to `ticks`. It is reported after the value changes. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerExpCooldownChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerExpCooldownChange(java.math.BigInteger player, java.lang.String name, java.lang.Integer ticks, CallbackInfo ci);
}