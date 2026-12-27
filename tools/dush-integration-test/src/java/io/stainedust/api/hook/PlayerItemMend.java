package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Mending repaired a server player's item with experience from an orb. `repair` is durability restored and `experience` is the orb's value. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerItemMend {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerItemMend(java.math.BigInteger player, java.lang.String name, java.lang.String item, java.lang.Integer repair, java.lang.Integer experience, CallbackInfo ci);
}