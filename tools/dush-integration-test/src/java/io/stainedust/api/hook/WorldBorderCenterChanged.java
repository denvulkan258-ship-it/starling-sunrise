package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After the server sets `level`'s border center, including an equal-value direct write. Read the named border with `event.level.world_border(host)`. Loads and client packets do not fire this hook. A panic is logged with the mod's ID, shown in an error toast and disables just that mod's callback for the session. Nested dispatch skips callbacks for this hook already running on the thread. Other refusals are logged each time.
 */
@SideAnnotation(Side.SERVER)
public interface WorldBorderCenterChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void worldBorderCenterChanged(java.lang.Object level, CallbackInfo ci);
}