package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A manual clock write is about to move the clock: `cause` is `command` for `/time` or `mod` for a level clock setter. Set `cancel` to keep `from`. Waking sleepers uses `sleep_finished_time` alone.
 */
public final class TimeSkip {
    public static final String ID = "time_skip";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:TimeSkipEvent";

    private TimeSkip() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
