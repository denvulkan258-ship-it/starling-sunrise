package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Enough players sleep in level `dimension` to skip the night (vanilla's `ServerLevel.tick`, once `SleepStatus.areEnoughSleeping` and `areEnoughDeepSleeping` both pass): the game is about to move the clock to the morning when `advance_time` is on (`sleep_finished_time`), wake every sleeping player, and end the rain when `advance_weather` is on. `percentage` is the `players_sleeping_percentage` game rule, `active` the players that count toward sleeping (not spectators) and `sleeping` those in bed. Asked once per tick while this holds, on the server, before the clock moves. Set `canceled` and none of it happens this tick: the clock stays, nobody is woken, the weather is kept, and `sleep_finished_time` and `time_skip` are not asked. The players stay in bed; vanilla's own checks still wake each one, such as at daytime (`can_continue_sleeping`). The night is not skipped either when the listeners' own writes leave too few players asleep, such as a sleeper's timer set back with `PlayerRef::set_sleep_timer`. NeoForge has no such event: its `SleepFinishedTimeEvent` cancels only the clock move.
 */
public final class SleepSkipNight {
    public static final String ID = "sleep_skip_night";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SleepSkipNightEvent";

    private SleepSkipNight() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
