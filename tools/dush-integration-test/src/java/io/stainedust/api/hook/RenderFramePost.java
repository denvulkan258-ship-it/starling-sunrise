package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Once a frame, in a world or not, right after the frame was rendered (NeoForge's `RenderFrameEvent.Post`). `elapsed` is the frame's time. It fires for a frame the renderer skipped too; `flip_frame` is the moment a frame was presented. `world_partial_tick` is the interpolation used by that frame, held while paused or frozen; `partial_tick` is the advancing window clock. Outside a world both use the window clock. Neither is recomputed after listeners run. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderFramePost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderFramePost(java.time.Duration elapsed, java.lang.Float worldpartialtick, java.lang.Float partialtick, CallbackInfo ci);
}