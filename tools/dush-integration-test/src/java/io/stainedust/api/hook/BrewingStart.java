package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A brewing stand at `pos` began brewing `ingredient`, after fuel and the timer were set. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BrewingStart {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void brewingStart(java.lang.Object pos, java.lang.String ingredient, CallbackInfo ci);
}