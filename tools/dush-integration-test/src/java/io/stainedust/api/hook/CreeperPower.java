package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Lightning charged a creeper.
 */
@SideAnnotation(Side.SERVER)
public interface CreeperPower {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void creeperPower(java.lang.Integer entity, java.lang.Object lightning, CallbackInfo ci);
}