package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob changed a block at `pos`, after the new state was applied.
 */
@SideAnnotation(Side.SERVER)
public interface EntityChangeBlock {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityChangeBlock(java.lang.Integer entity, java.lang.String kind, java.lang.Object pos, java.lang.String from, java.lang.String to, CallbackInfo ci);
}