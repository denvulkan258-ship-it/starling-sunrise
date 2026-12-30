package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Once a frame, in a world or not, right after the frame was rendered (NeoForge's `RenderFrameEvent.Post`). `elapsed` is the frame's time. It fires for a frame the renderer skipped too; `flip_frame` is the moment a frame was presented. `world_partial_tick` is the interpolation used by that frame, held while paused or frozen; `partial_tick` is the advancing window clock. Outside a world both use the window clock. Neither is recomputed after listeners run. Client-side.
 */
public final class RenderFramePost {
    public static final String ID = "render_frame_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private RenderFramePost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
