package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` touches the ground item entity `item` (`ItemEntity.playerTouch`), before its pickup delay and target are checked: it is asked on every tick the two touch, even while the item can't be taken. `Default` requires a live delay of exactly zero and no target or this player as the target. Set `True` to take it despite its delay or another player's target (a full inventory still leaves it), or `False` to veto this pickup attempt without changing the item's pickup delay (matching NeoForge `ItemEntityPickupEvent.Pre`). The last mod to set it decides. The handle reads and mutates the live ground item entity on both the host player and guest paths. Pickup inserts from the stack captured before Pre, without overwriting a replacement installed by the listener. Server-side.
 */
public final class ItemPickedUp {
    public static final String ID = "item_picked_up";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemPickedUpEvent";

    private ItemPickedUp() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
