package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player is about to open an inventory supplied by a block at `pos`. Set `cancel` to leave the inventory closed. The player's state is not swapped in.
 */
public final class InventoryBlockStart {
    public static final String ID = "inventory_block_start";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:InventoryBlockStartEvent";

    private InventoryBlockStart() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
