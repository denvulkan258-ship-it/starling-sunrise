package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The world frame's local, world-space rim and colored-light sources. Push requests; Sunrise validates and limits them before rendering. Called only while a world is visible.
 */
@SideAnnotation(Side.CLIENT)
public interface Visuals {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void visuals(java.util.List<java.lang.Object> rims, java.util.List<java.lang.Object> lights, CallbackInfo ci);
}