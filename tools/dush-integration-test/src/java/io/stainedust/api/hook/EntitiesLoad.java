package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Entities from `chunk` finished loading into the server world. `count` is the number of saved entity records read. This is an entity-storage notice; the terrain need not be loaded for the same column.
 */
@SideAnnotation(Side.SERVER)
public interface EntitiesLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entitiesLoad(java.lang.String dimension, java.lang.Object chunk, java.lang.Object count, CallbackInfo ci);
}