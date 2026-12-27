package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `MinecraftServer.onTickRateChanged`, before the server adjusts its autosave wait. Runs after every successful tick-rate write, including an equal value, before the server sends the resulting clock state. Also runs when a `/tick sprint` ends: on its own, by `/tick sprint stop` or by `/tick freeze`. Read the current rate with `host.tick_stats()`. Server-only: a client receiving the rate or reporting a sprint does not fire it. Calling `host.set_tick_rate` from a listener still writes the rate; nested dispatch skips callbacks for this hook already running on this thread. A panicking callback is logged with the mod's ID, shown in an error toast and disabled for the session. Phase and reentry refusals are logged each time without disabling the callback. A failure does not undo other writes the listener made. NeoForge has no counterpart.
 */
@SideAnnotation(Side.SERVER)
public interface ServerTickRateChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void serverTickRateChanged(CallbackInfo ci);
}