package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Farmland at `pos` is about to change moisture from `from` to `to`. Set `cancel` to keep its old moisture. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MoistureChange {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void moistureChange(java.lang.Object dimension, java.lang.Object pos, java.lang.Integer from, java.lang.Integer to, java.lang.Boolean cancel, CallbackInfo ci);
}