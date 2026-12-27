package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The world's spawn point changed to `pos` in level `dimension`, facing `angle`.
 */
@SideAnnotation(Side.SERVER)
public interface SpawnChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void spawnChange(java.lang.String dimension, java.lang.Object pos, java.lang.Object angle, CallbackInfo ci);
}