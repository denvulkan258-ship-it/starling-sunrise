package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Set up data-driven mod offscreen render passes at the start of level rendering, before world passes execute (NeoForge 26.3's `FrameGraphSetupEvent`, vanilla `FrameGraphBuilder`). Client-only, noncancellable. `view` lends the frame's `Camera`, world partial tick, game time, improved-transparency state and visible `RenderableSection` slice; `graph` allocates transient per-frame targets and records offscreen passes ordered relative to `RenderLevelStage` anchors, `LevelTargetBundle` built-in targets, and imported mod `RenderTargetRef` targets.
 */
@SideAnnotation(Side.CLIENT)
public interface FrameGraphSetup {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void frameGraphSetup(java.lang.Object view, java.lang.Object graph, CallbackInfo ci);
}