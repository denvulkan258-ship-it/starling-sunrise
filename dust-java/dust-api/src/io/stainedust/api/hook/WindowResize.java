package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After a window resize or applying a changed GUI scale, fullscreen, or Unicode font setting. `width` and `height` are physical pixels; `gui_width` and `gui_height` are scaled GUI pixels. Fires only when physical or scaled dimensions change.
 */
public final class WindowResize {
    public static final String ID = "window_resize";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private WindowResize() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
