package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A mouse button went up over the open screen (`ScreenEvent.MouseButtonReleased.Pre`, vanilla's `Screen.mouseReleased`), with the same `screen`, `button` and `modifiers` as `screen_mouse_button_pressed_pre` and fired at the same point. Set `canceled` and the release goes no further: a pressed slot keeps what it took and no drag, slider or scrollbar lets go. Cancel a release only when the press it ends was cancelled too: a release the screen took ends the drag or the scroll it began, as it does in vanilla, and no guard here un-cancels it. Same screens as the press; a press that opened another screen ends on that one.
 */
public final class ScreenMouseButtonReleasedPre {
    public static final String ID = "screen_mouse_button_released_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenMouseButtonReleasedPreEvent";

    private ScreenMouseButtonReleasedPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
