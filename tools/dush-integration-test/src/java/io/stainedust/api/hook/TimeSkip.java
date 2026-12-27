package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A manual clock write is about to move the clock: `cause` is `command` for `/time` or `mod` for a level clock setter. Set `cancel` to keep `from`. Waking sleepers uses `sleep_finished_time` alone.
 */
@SideAnnotation(Side.SERVER)
public interface TimeSkip {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void timeSkip(java.lang.String dimension, java.lang.Long from, java.lang.Long to, java.lang.String cause, java.lang.Boolean cancel, CallbackInfo ci);
}