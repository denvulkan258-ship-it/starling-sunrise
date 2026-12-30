package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A mouse wheel scroll that the receiving screen (and its mounted widgets) did not handle (`ScreenEvent.MouseScrolled.Post`, vanilla's `Screen.mouseScrolled` returning false): `scroll` and `modifiers` as in `screen_mouse_scrolled_pre`. Not cancellable. Fires on the receiving screen only when unhandled and when the matching Pre did not cancel it, on the window only, for real mouse input and not a pad's or keyboard focus's.
 */
public final class ScreenMouseScrolledPost {
    public static final String ID = "screen_mouse_scrolled_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenMouseScrolledPostEvent";

    private ScreenMouseScrolledPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
