package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player is about to enter a bed after the sleep checks pass. Set `cancel` to keep them out. The player's state is swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerBedEnter {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerBedEnter(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}