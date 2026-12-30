package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server tick of the stack a player carries in `slot`, where `Inventory.tick` calls `Item.inventoryTick`. `slot` uses the saved inventory numbers (0 to 35; armor 100 feet to 103 head; -106 off hand), and `selected` marks the held slot. `place` addresses that live slot: `ItemPlace::with_stack` lends its current stack, `ItemPlace::edit` edits its components within a transaction, and the ordinary slot operations can empty it. Later reads see earlier writes, but only Parts of the original `item` are called for this tick. Server-side, including player ticks while the world is frozen.
 */
public final class InventoryTick {
    public static final String ID = "inventory_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:InventoryTickEvent";

    private InventoryTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
