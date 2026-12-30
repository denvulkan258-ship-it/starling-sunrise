package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server raid at `pos` changed to `state` (`triggered`, `victory`, `loss` or `stopped`). `raid` identifies its owning level, including a parked level. A terminal raid already removed from storage cannot be read.
 */
public final class RaidStateChange {
    public static final String ID = "raid_state_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RaidStateChangeEvent";

    private RaidStateChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
