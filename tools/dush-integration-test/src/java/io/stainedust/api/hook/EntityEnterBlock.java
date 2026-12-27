package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A bee entered the hive at `pos` and was stored there.
 */
@SideAnnotation(Side.SERVER)
public interface EntityEnterBlock {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityEnterBlock(java.lang.Integer entity, java.lang.String kind, java.lang.Object pos, java.lang.String block, CallbackInfo ci);
}