package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A hopper is about to move one item between containers, a composter's bone meal included. Set `cancel` to leave it in its source slot. A chest boat or minecart is reported at the block it is in.
 */
@SideAnnotation(Side.SERVER)
public interface InventoryMoveItem {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void inventoryMoveItem(java.lang.Object source, java.lang.Object destination, java.lang.String item, java.lang.Boolean cancel, CallbackInfo ci);
}