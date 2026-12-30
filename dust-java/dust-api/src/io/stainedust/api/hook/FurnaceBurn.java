package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A furnace at `pos` consumed fuel and began or resumed burning it. `fuel` is the item consumed from its fuel slot. Server-side.
 */
public final class FurnaceBurn {
    public static final String ID = "furnace_burn";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FurnaceBurnEvent";

    private FurnaceBurn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
