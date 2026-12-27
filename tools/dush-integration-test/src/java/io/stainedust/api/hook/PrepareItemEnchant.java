package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Enchanting offers were calculated for a server player at `pos`. Change `costs` before they are sent to the menu.
 */
@SideAnnotation(Side.SERVER)
public interface PrepareItemEnchant {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void prepareItemEnchant(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Object costs, CallbackInfo ci);
}