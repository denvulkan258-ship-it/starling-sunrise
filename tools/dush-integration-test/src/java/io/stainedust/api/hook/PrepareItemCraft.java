package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A crafting-grid result was prepared for a server player; `pos` is the crafting table, or None for the inventory grid. Change `result` before it is sent. An accepted result retains valid damage even when it exceeds that stack's maximum durability.
 */
@SideAnnotation(Side.SERVER)
public interface PrepareItemCraft {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void prepareItemCraft(java.math.BigInteger player, java.lang.String name, java.util.Optional<java.lang.Object> pos, java.util.Optional<java.lang.Object> result, CallbackInfo ci);
}