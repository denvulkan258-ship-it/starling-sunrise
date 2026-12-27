package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server tick of the stack a player carries in `slot`, where `Inventory.tick` calls `Item.inventoryTick`. `slot` uses the saved inventory numbers (0 to 35; armor 100 feet to 103 head; -106 off hand), and `selected` marks the held slot. `place` addresses that live slot: `ItemPlace::with_stack` lends its current stack, `ItemPlace::edit` edits its components within a transaction, and the ordinary slot operations can empty it. Later reads see earlier writes, but only Parts of the original `item` are called for this tick. Server-side, including player ticks while the world is frozen.
 */
@SideAnnotation(Side.SERVER)
public interface InventoryTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void inventoryTick(java.lang.Object item, java.lang.Object place, java.lang.Integer slot, java.lang.Boolean selected, CallbackInfo ci);
}