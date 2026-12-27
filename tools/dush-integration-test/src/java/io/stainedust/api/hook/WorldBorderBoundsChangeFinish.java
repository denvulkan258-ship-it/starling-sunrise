package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * When a moving server border reaches its target size at the start of `level`'s normal tick, after the server's tick functions, including on an idle parked level. Starting or replacing an extent does not finish it. Read the final bounds with `event.level.world_border(host)`. A panic is logged with the mod's ID, shown in an error toast and disables just that mod's callback for the session. Nested dispatch skips callbacks for this hook already running on the thread. Other refusals are logged each time.
 */
@SideAnnotation(Side.SERVER)
public interface WorldBorderBoundsChangeFinish {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void worldBorderBoundsChangeFinish(java.lang.Object level, CallbackInfo ci);
}