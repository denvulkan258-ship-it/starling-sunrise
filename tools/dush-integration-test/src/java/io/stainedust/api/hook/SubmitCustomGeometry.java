package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Submit unlit geometry after particle submission, before opaque rendering (NeoForge 26.3 `SubmitCustomGeometryEvent`, vanilla `LevelRenderer.submitFeatures`). Client-only, noncancellable. `view` lends the frame's `Camera`, world partial tick, game time, improved-transparency state and visible `RenderableSection` slice. Submit from extracted state.
 */
@SideAnnotation(Side.CLIENT)
public interface SubmitCustomGeometry {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void submitCustomGeometry(java.lang.Object view, java.lang.Object draw, CallbackInfo ci);
}