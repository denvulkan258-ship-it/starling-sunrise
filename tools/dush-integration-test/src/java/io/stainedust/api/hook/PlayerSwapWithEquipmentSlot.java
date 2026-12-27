package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player swapped their main and off hands, after both inventory slots changed. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSwapWithEquipmentSlot {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerSwapWithEquipmentSlot(java.math.BigInteger player, java.lang.String name, java.lang.String slot, CallbackInfo ci);
}