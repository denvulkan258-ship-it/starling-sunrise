package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A mouse release after the receiving screen handled or declined it (`ScreenEvent.MouseButtonReleased.Post`). The matching Pre must not have cancelled. `screen`, `button` and `modifiers` come from the release's Pre, not the earlier press or a screen the release opened. Every listener sees `was_release_handled`, the original answer from the receiving handler. Completing quick-craft is not itself a handled release: the child still answers. An early swallowed container release is handled. Listeners share `result`: `TriState::Default` keeps that answer, `TriState::True` forces handled and `TriState::False` forces unhandled. An unhandled release can reach gameplay mappings if no screen remains open.
 */
public final class ScreenMouseButtonReleasedPost {
    public static final String ID = "screen_mouse_button_released_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenMouseButtonReleasedPostEvent";

    private ScreenMouseButtonReleasedPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
