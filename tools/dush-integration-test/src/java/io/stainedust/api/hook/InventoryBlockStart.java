package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player is about to open an inventory supplied by a block at `pos`. Set `cancel` to leave the inventory closed. The player's state is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface InventoryBlockStart {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void inventoryBlockStart(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}