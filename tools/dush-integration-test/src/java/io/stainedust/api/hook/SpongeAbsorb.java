package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A sponge at `pos` absorbed water and became wet. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface SpongeAbsorb {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void spongeAbsorb(java.lang.Object dimension, java.lang.Object pos, CallbackInfo ci);
}