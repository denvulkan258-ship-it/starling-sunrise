package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player selected a loom pattern, after the loom menu accepted the button. `pattern` is the zero-based button index. Server-side.
 */
public final class PlayerLoomPatternSelect {
    public static final String ID = "player_loom_pattern_select";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerLoomPatternSelectEvent";

    private PlayerLoomPatternSelect() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
