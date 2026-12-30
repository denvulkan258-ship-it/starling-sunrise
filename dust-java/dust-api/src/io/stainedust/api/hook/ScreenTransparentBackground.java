package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Screen.renderTransparentBackground`: draws the translucent dark background behind an in-game screen (inventory, container, creative, book, sign, editor). Set `canceled` (or return `Flow::Cancel`) to suppress the vanilla dark gradient, allowing a mod to draw its own background or apply menu background blur via `Host::apply_screen_blur`. API @API:screen_transparent_background@.
 */
public final class ScreenTransparentBackground {
    public static final String ID = "screen_transparent_background";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenTransparentBackgroundEvent";

    private ScreenTransparentBackground() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
