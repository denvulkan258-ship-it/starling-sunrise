package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerWakeUpEvent`: a server player is getting out of the bed at `pos` (`Player.stopSleepInBed`), heard first, while they still read as sleeping there. `wake_immediately` is vanilla's flag for skipping the wake-up fade: generic stop-sleeping, death and bed-missing wakes pass true; morning, explicit leave and bed-rule refusal pass false. `update_level` is false for morning, true for those individual wakes.
 */
public final class PlayerBedLeave {
    public static final String ID = "player_bed_leave";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerBedLeaveEvent";

    private PlayerBedLeave() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
