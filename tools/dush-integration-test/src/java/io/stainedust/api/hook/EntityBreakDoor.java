package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob broke the door at `pos`.
 */
@SideAnnotation(Side.SERVER)
public interface EntityBreakDoor {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityBreakDoor(java.lang.Integer entity, java.lang.String kind, java.lang.Object pos, CallbackInfo ci);
}