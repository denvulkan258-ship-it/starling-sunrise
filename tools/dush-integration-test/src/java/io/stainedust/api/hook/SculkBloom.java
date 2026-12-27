package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A sculk catalyst at `pos` has begun blooming after taking experience. The catalyst block state has changed. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface SculkBloom {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void sculkBloom(java.lang.String dimension, java.lang.Object pos, CallbackInfo ci);
}