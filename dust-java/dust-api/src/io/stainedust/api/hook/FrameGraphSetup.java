package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Set up data-driven mod offscreen render passes at the start of level rendering, before world passes execute (NeoForge 26.3's `FrameGraphSetupEvent`, vanilla `FrameGraphBuilder`). Client-only, noncancellable. `view` lends the frame's `Camera`, world partial tick, game time, improved-transparency state and visible `RenderableSection` slice; `graph` allocates transient per-frame targets and records offscreen passes ordered relative to `RenderLevelStage` anchors, `LevelTargetBundle` built-in targets, and imported mod `RenderTargetRef` targets.
 */
public final class FrameGraphSetup {
    public static final String ID = "frame_graph_setup";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FrameGraphSetupEvent";

    private FrameGraphSetup() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
