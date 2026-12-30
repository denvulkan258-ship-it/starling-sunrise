package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` picked up all or part of the stack of the ground item entity `item` (`ItemEntity.playerTouch`, right after `Inventory.add` took some of it), the entity `item_picked_up` named. `original` is a copy of the stack as it lay before the pickup: changing it does nothing. `remaining` is the part of the captured `original` that did not fit, or `None` if it all fit. If Pre replaced the live stack, that replacement remains on `item` unless a Post listener changes `remaining`. The amount taken is `original`'s count less `remaining`'s. A mod that removes the item entity meanwhile keeps it removed: no take animation, the stat and criteria still run. Not called when `item_picked_up` refused the pickup or the inventory took nothing; a forced `True` from `item_picked_up` changes none of this. A creative player always takes the whole stack. Server-side.
 */
public final class ItemPickedUpPost {
    public static final String ID = "item_picked_up_post";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 6;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemPickedUpPostEvent";

    private ItemPickedUpPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
