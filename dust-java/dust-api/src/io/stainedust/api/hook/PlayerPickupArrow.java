package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player picked up an arrow after it was removed and its pickup was applied. `item` is the arrow's pickup item id. Server-side.
 */
public final class PlayerPickupArrow {
    public static final String ID = "player_pickup_arrow";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerPickupArrowEvent";

    private PlayerPickupArrow() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
