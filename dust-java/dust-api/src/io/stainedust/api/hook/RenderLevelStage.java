package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Observe or draw world geometry at an active stage of a world view (NeoForge 26.3's `RenderLevelStageEvent`). NeoForge's `RenderLevelStageEvent.AfterSky` runs once when `LevelRenderer.addSkyPass` adds the sky pass, after the engine or classic pack's sky work even if no geometry was visible. A classic pack's `AfterLevel` follows its world passes, before composition and the engine hand overlay. `context` exposes `StagePass::None` for those two stages, `StagePass::World` for standard pass stages, and `StagePass::Oit` for `OitTranslucent` sub-passes. Client-only, noncancellable.
 */
public final class RenderLevelStage {
    public static final String ID = "render_level_stage";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderLevelStageEvent";

    private RenderLevelStage() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
