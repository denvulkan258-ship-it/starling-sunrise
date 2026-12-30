package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A Nether portal was built for a dimension travel, or an End platform was made for an arrival. `pos` is the lower corner of the Nether portal rectangle or the End platform origin. The completed blocks are already in the world.
 */
public final class PortalCreate {
    public static final String ID = "portal_create";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PortalCreateEvent";

    private PortalCreate() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
