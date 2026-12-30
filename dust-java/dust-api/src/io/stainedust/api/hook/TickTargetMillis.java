package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * How many milliseconds a client tick lasts (`Minecraft.getTickTargetMillis`, the target the window's `DeltaTracker.Timer` divides the frame's time by): `millis` comes in as vanilla's (50 at 20 ticks a second, longer when the server's `/tick rate` is slower); set it to speed up or slow down the client's fixed-step clock, a "timer". Asked once a frame, in menus too, before the frame's client ticks run (at most ten a frame). An answer that is not a finite number above zero keeps vanilla's. Only the window's clock changes: a server still ticks at its own rate. Client-side. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
public final class TickTargetMillis {
    public static final String ID = "tick_target_millis";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private TickTargetMillis() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
