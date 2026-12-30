package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player finished loading the world around them after joining, respawning or changing dimension. The guest's state is not swapped in. Server-side.
 */
public final class PlayerClientLoadedWorld {
    public static final String ID = "player_client_loaded_world";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerClientLoadedWorldEvent";

    private PlayerClientLoadedWorld() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
