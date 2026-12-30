package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a level's tick pass on either logical side. `level` identifies the level. The server ticks eligible levels in its loaded creation order. `host.server_has_time()` says whether optional work still fits in the tick (`LevelTickEvent.hasTime`); always true on a client.
 */
public final class LevelTickPre {
    public static final String ID = "level_tick_pre";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private LevelTickPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
