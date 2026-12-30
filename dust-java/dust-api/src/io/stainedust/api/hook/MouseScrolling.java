package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Gameplay scrolling after accumulation, before hotbar/spectator handling. `scroll` is scaled x/y, `accumulated` whole x/y steps, `buttons` left/middle/right, and `cursor` the GUI position. Cancel skips gameplay scrolling.
 */
public final class MouseScrolling {
    public static final String ID = "mouse_scrolling";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private MouseScrolling() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
