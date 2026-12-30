package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After the server sets `level`'s border size. `lerp_ticks` is `None` for a fixed size and `Some(requested_ticks)` for a timed write, including a timed equal-size write. A timed equal-size write doesn't start a moving extent. Loads and client packets do not fire this hook. A panic is logged with the mod's ID, shown in an error toast and disables just that mod's callback for the session. Nested dispatch skips callbacks for this hook already running on the thread. Other refusals are logged each time.
 */
public final class WorldBorderBoundsChanged {
    public static final String ID = "world_border_bounds_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private WorldBorderBoundsChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
