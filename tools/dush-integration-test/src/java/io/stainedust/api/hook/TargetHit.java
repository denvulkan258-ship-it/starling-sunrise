package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A projectile hit the target block at `pos`, which now has `strength` output power. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface TargetHit {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void targetHit(java.lang.String dimension, java.lang.Object pos, java.lang.Integer strength, CallbackInfo ci);
}