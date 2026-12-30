package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * How many players must sleep in level `dimension` to skip the night: vanilla's `SleepStatus.sleepersNeeded`. `needed` arrives with vanilla's answer, `percentage` (the `players_sleeping_percentage` game rule) of the `active` players that count toward sleeping (not spectators), rounded up and at least 1; set it to your own count for this level and tick. An answer below 1 counts as 1. Asked on the server wherever vanilla reads the count: the night-skip check of `ServerLevel.tick` (`areEnoughSleeping` and `areEnoughDeepSleeping`, before `sleep_skip_night`) and the "n/m players sleeping" announcement, which shows the answered count. Not asked when `percentage` is over 100, where vanilla never skips the night. Asked each tick, so answer from what you already hold; don't change the world here.
 */
public final class SleepersNeeded {
    public static final String ID = "sleepers_needed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SleepersNeededEvent";

    private SleepersNeeded() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
