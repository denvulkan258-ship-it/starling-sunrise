package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A network or fake guest was kicked, after the hub recorded the rendered `reason`. The guest's state is swapped in unless they were already removed in the same poll.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerKicked {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerKicked(java.math.BigInteger player, java.lang.String name, java.lang.String reason, CallbackInfo ci);
}