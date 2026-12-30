package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The world is drawn (see [`WorldDrawn`]). Not called on the title screen's panorama.
 */
public final class WorldDrawn {
    public static final String ID = "world_drawn";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private WorldDrawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
