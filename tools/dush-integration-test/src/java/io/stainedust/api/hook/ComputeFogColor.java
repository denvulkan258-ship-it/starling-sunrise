package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Computed world fog RGB, after ordinary effects and before upload. Title panoramas skip it. Only finite RGB components in 0..=1 are accepted; alpha and distances stay unchanged.
 */
@SideAnnotation(Side.CLIENT)
public interface ComputeFogColor {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void computeFogColor(java.lang.Float partial, java.lang.Object camera, java.lang.Object fogtype, java.lang.Object rgb, CallbackInfo ci);
}