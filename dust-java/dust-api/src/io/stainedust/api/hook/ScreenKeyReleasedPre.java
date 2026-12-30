package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before the currently open screen handles a named key's release. Window releases, control-socket `key ... up`, and the release phase of `key ... tap` reach the current receiving screen, even if it did not see the press. Cancel skips the screen handler and Post. A cancelled window Pre still releases the device key and applies mapped keyboard release cleanup. A cancelled socket Pre skips the ordinary control-key release; a held mapping can stay down. Cancelling an unhandled release in Post instead skips normal mapped release on either route, after the screen has declined.
 */
public final class ScreenKeyReleasedPre {
    public static final String ID = "screen_key_released_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenKeyReleasedPreEvent";

    private ScreenKeyReleasedPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
