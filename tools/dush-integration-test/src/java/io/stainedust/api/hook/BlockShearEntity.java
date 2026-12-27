package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A dispenser sheared `entity` of kind `kind` at the block in front of its own block at `pos`, after the shearing effects. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BlockShearEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockShearEntity(java.lang.String dimension, java.lang.Object pos, java.lang.Integer entity, java.lang.String kind, CallbackInfo ci);
}