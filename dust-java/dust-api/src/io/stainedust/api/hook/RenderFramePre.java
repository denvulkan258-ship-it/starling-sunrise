package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Once a frame, in a world or not, after Sunrise's extras and just before the frame is rendered (NeoForge's `RenderFrameEvent.Pre`). `elapsed` is the frame's time. `world_partial_tick` is the interpolation about to be drawn, held while paused or frozen; `partial_tick` is the window clock, which keeps advancing. Outside a world both use the window clock. Listener writes do not change this frame's captured interpolation. Client-side.
 */
public final class RenderFramePre {
    public static final String ID = "render_frame_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private RenderFramePre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
