package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The frame rate this window is about to be held to: Max Framerate after the inactivity throttle and Battery Mode (260 is unlimited). `focused` is whether the window has focus, `minimized` whether it is minimised and `in_world` whether a world is open. A mod's answer takes the game's place, as a frame-rate mod does for a window in the background: lower it, or raise it above the game's own throttles for menus and idle windows, up to unlimited (260; anything above counts as 260). Set 0 to skip the frame's render: nothing is drawn or presented, and the loop waits as it would at 10 frames a second, so the game goes on ticking. A skipped frame fires neither `render_frame_pre` nor `render_frame_post`. Below 0 keeps the game's limit.
 */
public final class FramerateLimit {
    public static final String ID = "framerate_limit";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private FramerateLimit() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
