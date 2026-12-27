package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player ignited a creeper with an item.
 */
@SideAnnotation(Side.SERVER)
public interface CreeperIgnite {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void creeperIgnite(java.lang.Integer entity, java.math.BigInteger player, java.lang.String item, CallbackInfo ci);
}