package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player threw an egg, after its projectile was launched and the use was applied. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerEggThrow {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerEggThrow(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}