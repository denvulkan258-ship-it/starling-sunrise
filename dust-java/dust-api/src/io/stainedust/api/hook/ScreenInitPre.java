package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a screen builds its default widgets (`ScreenEvent.Init.Pre`, vanilla's `Screen.init` / `Screen.rebuildWidgets`). Use `event.widgets` to mount widgets before the screen's own controls or remove widgets added by earlier `screen_init_pre` listeners. Cancelling suppresses the screen's own widgets only; the background, slots and pages still draw. `screen_init_post` still fires afterward with any widgets added here. A panicking listener publishes no edits and leaves cancellation unchanged. Vanilla Options subscreens report their own `ScreenView.id` (`video_settings`, `sound_options`, `controls`, etc.).
 */
public final class ScreenInitPre {
    public static final String ID = "screen_init_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenInitPreEvent";

    private ScreenInitPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
