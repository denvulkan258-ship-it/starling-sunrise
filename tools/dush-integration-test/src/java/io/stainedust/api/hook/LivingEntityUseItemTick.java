package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Each living tick that `entity` may still use `stack` in `hand`. `entity` is as in `living_entity_use_item_start`; `duration` replaces the remaining-ticks counter, not the original use duration. The order is the may-still-use check, this event, the per-tick effects only while the counter is above 0, then the decrement and server finish. On the server, canceling (which leaves -1), or setting 0 or below, finishes the use after the decrement: food is eaten, potions applied, `living_entity_use_item_finish` fires, and the use is cleared. Setting 1 runs the effects and finishes in this same tick. This path never calls release-using: a bow fires nothing. A use-on-release item (a crossbow) does not finish here; its counter goes negative until release. On the client cancellation sets the counter to -1 before decrement and skips effects; the negative countdown continues until server completion or release. In contrast, canceling Start prevents the use beginning (duration 0 does begin it); canceling Stop skips only release-using. Finish is not cancellable, but its result stack may be replaced. Both sides: change the world only on the server, not on a server's client. Runs every tick of every use; check the item first.
 */
@SideAnnotation(Side.BOTH)
public interface LivingEntityUseItemTick {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingEntityUseItemTick(java.lang.Object stack, java.util.Optional<java.lang.Integer> entity, java.lang.Object hand, java.lang.Integer duration, java.lang.Boolean canceled, CallbackInfo ci);
}