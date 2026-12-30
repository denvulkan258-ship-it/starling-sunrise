package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A mouse press after the receiving screen handled or declined it (`ScreenEvent.MouseButtonPressed.Post`). The matching Pre must not have cancelled. `screen`, `button`, `modifiers` and `double_click` are the press Pre values, even if the press closed or replaced that screen. Every listener sees `was_click_handled`, the receiving handler's original answer. A hit on the first child counts as handled even when that child declines and does not take focus. Listeners share `result`: `TriState::Default` keeps that answer, `TriState::True` forces handled and `TriState::False` forces unhandled. The final answer controls double-click history and whether the press can reach gameplay mappings if no screen remains open.
 */
public final class ScreenMouseButtonPressedPost {
    public static final String ID = "screen_mouse_button_pressed_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenMouseButtonPressedPostEvent";

    private ScreenMouseButtonPressedPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
