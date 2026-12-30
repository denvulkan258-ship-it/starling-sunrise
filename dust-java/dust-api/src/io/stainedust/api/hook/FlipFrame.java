package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Once for each frame presented, in a world or not, after that frame's `render_frame_post` (NeoForge's `FlipFrameEvent`): the place to rotate per-frame GPU data. Not cancellable. A frame that was not presented does not fire it. Client-side.
 */
public final class FlipFrame {
    public static final String ID = "flip_frame";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private FlipFrame() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
