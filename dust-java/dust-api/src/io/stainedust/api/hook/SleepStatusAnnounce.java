package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The players or the sleepers of level `dimension` changed, and the game is about to show everyone the action-bar line "n/m players sleeping", or "Sleeping through this night" once enough are in bed (vanilla's `ServerLevel.announceSleepStatus`, reached from `updateSleepingPlayerList`). Asked after vanilla's own checks passed: the `players_sleeping_percentage` rule allows sleeping through nights (`canSleepThroughNights`) and the world is not a single-player one that is not published. It is not asked when nothing changed or the line would not be sent. `sleeping` is how many players are in bed, `active` how many count toward sleeping (not spectators), `percentage` the `players_sleeping_percentage` game rule and `needed` vanilla's `SleepStatus.sleepersNeeded` for it. `skipping_night` is true when the line is "Sleeping through this night" (`areEnoughSleeping`), false for the count. `line` starts as vanilla's component and is what every player receives, so a listener may replace it; a later mod reads what an earlier one set. Server-side. Set `canceled` and nobody gets the line. Only the line is dropped: who sleeps and when the night skips are unchanged (`sleep_skip_night`). NeoForge has no such event.
 */
public final class SleepStatusAnnounce {
    public static final String ID = "sleep_status_announce";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SleepStatusAnnounceEvent";

    private SleepStatusAnnounce() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
