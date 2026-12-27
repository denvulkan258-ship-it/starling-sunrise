package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * World field of view in degrees, after camera easing and fluid/death adjustment, before projection and Nausea spin. There is no separate engine zoom pass. Called for world rendering and near-plane overlays; hand/HUD FOV uses its own path. Only finite values in 1..=179 degrees replace the computed FOV.
 */
@SideAnnotation(Side.CLIENT)
public interface ComputeFov {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void computeFov(java.lang.Float partial, java.lang.Object camera, java.lang.Float degrees, CallbackInfo ci);
}