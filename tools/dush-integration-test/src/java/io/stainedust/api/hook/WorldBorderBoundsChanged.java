package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After the server sets `level`'s border size. `lerp_ticks` is `None` for a fixed size and `Some(requested_ticks)` for a timed write, including a timed equal-size write. A timed equal-size write doesn't start a moving extent. Loads and client packets do not fire this hook. A panic is logged with the mod's ID, shown in an error toast and disables just that mod's callback for the session. Nested dispatch skips callbacks for this hook already running on the thread. Other refusals are logged each time.
 */
@SideAnnotation(Side.SERVER)
public interface WorldBorderBoundsChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void worldBorderBoundsChanged(java.lang.Object level, java.util.Optional<java.lang.Long> lerpticks, CallbackInfo ci);
}