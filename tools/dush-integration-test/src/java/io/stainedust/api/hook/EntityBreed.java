package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Two mobs completed a breeding action. `child` is absent when vanilla lays an egg instead of creating a baby.
 */
@SideAnnotation(Side.SERVER)
public interface EntityBreed {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityBreed(java.lang.Integer parent, java.lang.Integer partner, java.util.Optional<java.lang.Integer> child, CallbackInfo ci);
}