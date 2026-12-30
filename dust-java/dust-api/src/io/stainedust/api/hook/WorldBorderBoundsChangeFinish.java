package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * When a moving server border reaches its target size at the start of `level`'s normal tick, after the server's tick functions, including on an idle parked level. Starting or replacing an extent does not finish it. Read the final bounds with `event.level.world_border(host)`. A panic is logged with the mod's ID, shown in an error toast and disables just that mod's callback for the session. Nested dispatch skips callbacks for this hook already running on the thread. Other refusals are logged each time.
 */
public final class WorldBorderBoundsChangeFinish {
    public static final String ID = "world_border_bounds_change_finish";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private WorldBorderBoundsChangeFinish() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
