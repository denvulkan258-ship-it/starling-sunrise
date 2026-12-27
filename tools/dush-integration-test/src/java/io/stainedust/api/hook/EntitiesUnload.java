package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Entities in `chunk` left the active server world and were queued for saving. `count` is the number of entity records. An idle column sweep waits for its writes: a refused record leaves the column and its entities resident instead of sending their unload notices.
 */
@SideAnnotation(Side.SERVER)
public interface EntitiesUnload {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entitiesUnload(java.lang.String dimension, java.lang.Object chunk, java.lang.Object count, CallbackInfo ci);
}