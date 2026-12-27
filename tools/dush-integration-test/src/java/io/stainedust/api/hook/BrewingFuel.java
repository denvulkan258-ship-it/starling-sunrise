package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A brewing stand at `pos` consumed `fuel` and gained brewing fuel. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BrewingFuel {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void brewingFuel(java.lang.Object pos, java.lang.String fuel, CallbackInfo ci);
}