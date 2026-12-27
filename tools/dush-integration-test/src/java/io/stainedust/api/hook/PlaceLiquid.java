package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `LiquidBlockContainer.placeLiquid`, before the template fills `state` at `pos`. A bucket supplies a source `fluid`; spreading supplies the state that would flow there. Live structure templates supply the displaced fluid or a neighbouring source, without asking `can_place_liquid`. The first `Some(bool)` replaces the template. Return true after storing the fluid and scheduling any tick it needs, or false when it was not placed. `None` leaves it to the next part, then to the template. A plain bucket still empties on false, unlike a validated fluid-container operation. Server only. As in vanilla, what a part writes stays written whatever it answers: player buckets and the fluid utility keep its writes in the outer transaction (a panicking part's are discarded), and spreading, dispensers and live template restores write through the direct level write host. If a transaction is open, those direct paths log and skip the part, leaving the template's answer. On either host, `container_signal` reads stored slots without generating deferred loot.
 */
@SideAnnotation(Side.SERVER)
public interface PlaceLiquid {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void placeLiquid(java.lang.Object pos, java.lang.Object state, java.lang.Object fluid, java.util.Optional<java.lang.Boolean> answer, java.lang.Object ticks, CallbackInfo ci);
}