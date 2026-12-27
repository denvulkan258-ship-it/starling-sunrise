package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A firework rocket completed its explosion effects.
 */
@SideAnnotation(Side.SERVER)
public interface FireworkExplode {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void fireworkExplode(java.lang.Integer entity, java.lang.Object pos, java.lang.Object bursts, CallbackInfo ci);
}