package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` picked up all or part of the stack of the ground item entity `item` (`ItemEntity.playerTouch`, right after `Inventory.add` took some of it), the entity `item_picked_up` named. `original` is a copy of the stack as it lay before the pickup: changing it does nothing. `remaining` is the part of the captured `original` that did not fit, or `None` if it all fit. If Pre replaced the live stack, that replacement remains on `item` unless a Post listener changes `remaining`. The amount taken is `original`'s count less `remaining`'s. A mod that removes the item entity meanwhile keeps it removed: no take animation, the stat and criteria still run. Not called when `item_picked_up` refused the pickup or the inventory took nothing; a forced `True` from `item_picked_up` changes none of this. A creative player always takes the whole stack. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ItemPickedUpPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void itemPickedUpPost(java.math.BigInteger player, java.lang.Object item, java.lang.Object original, java.util.Optional<java.lang.Object> remaining, CallbackInfo ci);
}