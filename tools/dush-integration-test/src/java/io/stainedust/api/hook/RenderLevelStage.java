package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Observe or draw world geometry at an active stage of a world view (NeoForge 26.3's `RenderLevelStageEvent`). NeoForge's `RenderLevelStageEvent.AfterSky` runs once when `LevelRenderer.addSkyPass` adds the sky pass, after the engine or classic pack's sky work even if no geometry was visible. A classic pack's `AfterLevel` follows its world passes, before composition and the engine hand overlay. `context` exposes `StagePass::None` for those two stages, `StagePass::World` for standard pass stages, and `StagePass::Oit` for `OitTranslucent` sub-passes. Client-only, noncancellable.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderLevelStage {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderLevelStage(java.lang.Object stage, java.lang.Object view, java.lang.Object context, CallbackInfo ci);
}