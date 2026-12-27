package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The server completed a world save cycle. `wait` says chunk writes were flushed before returning. This includes the integrated server's initial save before `server_starting`; the final save comes after player removal. A listener panic discards that listener's journaled writes and disables this callback for the session. It does not fail the save or skip level close.
 */
@SideAnnotation(Side.SERVER)
public interface WorldSaved {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void worldSaved(java.lang.Boolean wait, CallbackInfo ci);
}