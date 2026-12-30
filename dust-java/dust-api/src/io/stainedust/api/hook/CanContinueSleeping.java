package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `CanContinueSleepingEvent`: a sleeping living entity's check that it may go on sleeping, run each tick for a server player the dead and health checks would not already wake, and for a sleeping villager or wandering trader. `entity` is its UUID, `name` a player's name (empty for a mob) and `kind` its type (`minecraft:player`). `problem` is what vanilla found (`getProblem`): `NotPossibleHere` when the bed at `pos` is gone, `NotPossibleNow` when a player's bed rule no longer lets them sleep (daytime), none when nothing is wrong. `may_continue` starts empty, meaning `problem.is_none()` (`mayContinueSleeping`); set it `Some(true)` to keep them asleep, `Some(false)` to wake them. The player's state is not swapped in on a guest tick.
 */
public final class CanContinueSleeping {
    public static final String ID = "can_continue_sleeping";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:CanContinueSleepingEvent";

    private CanContinueSleeping() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
