package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.CLIENT)
public interface AddSectionGeometry {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void addSectionGeometry(java.lang.Object renderers, CallbackInfo ci);
}