package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `LiquidBlockContainer.placeLiquid`, before the template fills `state` at `pos`. A bucket supplies a source `fluid`; spreading supplies the state that would flow there. Live structure templates supply the displaced fluid or a neighbouring source, without asking `can_place_liquid`. The first `Some(bool)` replaces the template. Return true after storing the fluid and scheduling any tick it needs, or false when it was not placed. `None` leaves it to the next part, then to the template. A plain bucket still empties on false, unlike a validated fluid-container operation. Server only. As in vanilla, what a part writes stays written whatever it answers: player buckets and the fluid utility keep its writes in the outer transaction (a panicking part's are discarded), and spreading, dispensers and live template restores write through the direct level write host. If a transaction is open, those direct paths log and skip the part, leaving the template's answer. On either host, `container_signal` reads stored slots without generating deferred loot.
 */
public final class PlaceLiquid {
    public static final String ID = "place_liquid";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private PlaceLiquid() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
