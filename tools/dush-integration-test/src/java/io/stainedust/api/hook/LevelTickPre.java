package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a level's tick pass on either logical side. `level` identifies the level. The server ticks eligible levels in its loaded creation order. `host.server_has_time()` says whether optional work still fits in the tick (`LevelTickEvent.hasTime`); always true on a client.
 */
@SideAnnotation(Side.BOTH)
public interface LevelTickPre {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void levelTickPre(java.lang.Object level, CallbackInfo ci);
}