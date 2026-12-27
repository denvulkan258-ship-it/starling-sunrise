package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterPresetEditors {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerPresetEditors(java.util.List<java.lang.Object> editors, CallbackInfo ci);
}