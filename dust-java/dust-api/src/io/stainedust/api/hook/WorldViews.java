package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Asked once as each frame is built (not on the title screen's panorama): push the world views (see [`WorldView`]) your mod wants drawn this frame, each parent before the views seen in it. The world is drawn again from each one's camera into a target of its own.
 */
public final class WorldViews {
    public static final String ID = "world_views";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private WorldViews() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
