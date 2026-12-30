package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After the server sets `level`'s border center, including an equal-value direct write. Read the named border with `event.level.world_border(host)`. Loads and client packets do not fire this hook. A panic is logged with the mod's ID, shown in an error toast and disables just that mod's callback for the session. Nested dispatch skips callbacks for this hook already running on the thread. Other refusals are logged each time.
 */
public final class WorldBorderCenterChanged {
    public static final String ID = "world_border_center_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private WorldBorderCenterChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
