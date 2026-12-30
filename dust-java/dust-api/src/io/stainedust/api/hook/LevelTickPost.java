package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After a successful level tick pass on either logical side; never after a failed tick. The server ticks eligible levels in its loaded creation order. `host.server_has_time()` says whether optional work still fits in the tick (`LevelTickEvent.hasTime`); always true on a client.
 */
public final class LevelTickPost {
    public static final String ID = "level_tick_post";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private LevelTickPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
