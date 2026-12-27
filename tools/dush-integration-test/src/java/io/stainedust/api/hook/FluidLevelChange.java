package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A flowing fluid at `pos` is about to change level. `fluid` is `water` or `lava`; the levels are 0 through 8. Set `cancel` to keep the old level. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FluidLevelChange {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void fluidLevelChange(java.lang.Object dimension, java.lang.Object pos, java.lang.String fluid, java.lang.Integer from, java.lang.Integer to, java.lang.Boolean cancel, CallbackInfo ci);
}