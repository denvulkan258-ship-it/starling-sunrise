package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player finished loading the world around them after joining, respawning or changing dimension. The guest's state is not swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerClientLoadedWorld {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerClientLoadedWorld(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}