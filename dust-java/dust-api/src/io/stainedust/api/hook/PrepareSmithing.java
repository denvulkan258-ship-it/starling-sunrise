package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A smithing result was prepared for a server player at `pos`. Change it before it is sent.
 */
public final class PrepareSmithing {
    public static final String ID = "prepare_smithing";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:PrepareSmithingEvent";

    private PrepareSmithing() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
