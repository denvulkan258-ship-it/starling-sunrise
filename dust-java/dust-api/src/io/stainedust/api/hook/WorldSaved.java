package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The server completed a world save cycle. `wait` says chunk writes were flushed before returning. This includes the integrated server's initial save before `server_starting`; the final save comes after player removal. A listener panic discards that listener's journaled writes and disables this callback for the session. It does not fail the save or skip level close.
 */
public final class WorldSaved {
    public static final String ID = "world_saved";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private WorldSaved() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
