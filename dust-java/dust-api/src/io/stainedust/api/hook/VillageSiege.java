package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A village siege found a spawn position on the server. Set `canceled` to stop the siege. There is one siege per dimension.
 */
public final class VillageSiege {
    public static final String ID = "village_siege";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:VillageSiegeEvent";

    private VillageSiege() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
