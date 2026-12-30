package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A guest asked to complete `command`; owned API `Suggestion` records may be added to or filtered from `suggestions`. `range` is the replaced byte range. The game snapshots completions only when a listener subscribes.
 */
public final class TabComplete {
    public static final String ID = "tab_complete";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private TabComplete() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
