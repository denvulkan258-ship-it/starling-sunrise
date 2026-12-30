package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A hopper is about to move one item between containers, a composter's bone meal included. Set `cancel` to leave it in its source slot. A chest boat or minecart is reported at the block it is in.
 */
public final class InventoryMoveItem {
    public static final String ID = "inventory_move_item";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:InventoryMoveItemEvent";

    private InventoryMoveItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
