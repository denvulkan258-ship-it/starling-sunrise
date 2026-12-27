package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player launched with a riptide trident, after the velocity, spin attack and grounded lift have been applied. The player's state is swapped in. No reply is needed.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRiptide {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerRiptide(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}