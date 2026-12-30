package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The foreground `screen` is being replaced (`ScreenEvent.Closing`), after `screen_opening` let it. This includes a prompt or editor replaced by chat, an outgoing chat instance even when the new one has the same ID, and transitions between distinct vanilla Options subscreens (`options`, `video_settings`, `sound_options`, `controls`, `key_binds`, `mouse_settings`, `chat_options`, `accessibility_options`, `language_select`, `font_options`, `resource_packs`, `skin_customization`, `online_options`, `credits_and_attribution`, `hdr_calibration`).
 */
public final class ScreenClosing {
    public static final String ID = "screen_closing";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenClosingEvent";

    private ScreenClosing() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
