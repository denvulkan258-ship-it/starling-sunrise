package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterBlockTintSources {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerBlockTintSources(java.lang.Object sources, CallbackInfo ci);
}