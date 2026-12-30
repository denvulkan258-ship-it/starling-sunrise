package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After a screen's preedit handler (`ScreenEvent.Preedit.Post`) and only when no text field took the composition (the handler returned false: vanilla's focused field takes it, so this is a preedit no field wanted) and `screen_preedit_pre` did not cancel. Reports the receiver captured at Pre. A built-in mounted `TextField` can consume preedit; a custom `ScreenWidget` does not. Same arguments as Pre.
 */
public final class ScreenPreeditPost {
    public static final String ID = "screen_preedit_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenPreeditPostEvent";

    private ScreenPreeditPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
