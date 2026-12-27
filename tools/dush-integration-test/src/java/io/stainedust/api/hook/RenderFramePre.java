package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Once a frame, in a world or not, after Sunrise's extras and just before the frame is rendered (NeoForge's `RenderFrameEvent.Pre`). `elapsed` is the frame's time. `world_partial_tick` is the interpolation about to be drawn, held while paused or frozen; `partial_tick` is the window clock, which keeps advancing. Outside a world both use the window clock. Listener writes do not change this frame's captured interpolation. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderFramePre {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderFramePre(java.time.Duration elapsed, java.lang.Float worldpartialtick, java.lang.Float partialtick, CallbackInfo ci);
}