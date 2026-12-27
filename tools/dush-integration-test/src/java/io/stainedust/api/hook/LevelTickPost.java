package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After a successful level tick pass on either logical side; never after a failed tick. The server ticks eligible levels in its loaded creation order. `host.server_has_time()` says whether optional work still fits in the tick (`LevelTickEvent.hasTime`); always true on a client.
 */
@SideAnnotation(Side.BOTH)
public interface LevelTickPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void levelTickPost(java.lang.Object level, CallbackInfo ci);
}