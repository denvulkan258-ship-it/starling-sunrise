package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Final world fog, after the computed color hook, ordinary calculations and Sunrise's fog option, before upload. Title panoramas skip it. Invalid color or distance values retain the original whole fog.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderFog {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderFog(java.lang.Float partial, java.lang.Object camera, java.lang.Object fogtype, java.lang.Object fog, CallbackInfo ci);
}