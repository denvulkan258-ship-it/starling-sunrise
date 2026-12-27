package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.BOTH)
public interface Prepare {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void prepare(java.lang.Object context, java.lang.Object arg2, CallbackInfo ci);
}