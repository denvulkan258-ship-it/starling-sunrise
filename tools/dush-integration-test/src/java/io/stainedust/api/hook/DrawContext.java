package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.BOTH)
public interface DrawContext {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void drawContext(CallbackInfo ci);
}