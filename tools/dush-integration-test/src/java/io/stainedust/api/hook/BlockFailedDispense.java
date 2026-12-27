package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A dispenser at `pos` failed to dispense `item`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BlockFailedDispense {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockFailedDispense(java.lang.String dimension, java.lang.Object pos, java.lang.String item, CallbackInfo ci);
}