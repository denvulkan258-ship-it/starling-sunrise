package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An experience bottle broke and its experience was awarded.
 */
@SideAnnotation(Side.SERVER)
public interface ExpBottle {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void expBottle(java.lang.Object pos, java.lang.Integer experience, CallbackInfo ci);
}