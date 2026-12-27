package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterEntityRenderers {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerEntityRenderers(java.lang.Object renderers, CallbackInfo ci);
}