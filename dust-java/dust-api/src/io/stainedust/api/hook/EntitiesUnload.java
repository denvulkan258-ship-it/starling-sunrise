package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Entities in `chunk` left the active server world and were queued for saving. `count` is the number of entity records. An idle column sweep waits for its writes: a refused record leaves the column and its entities resident instead of sending their unload notices.
 */
public final class EntitiesUnload {
    public static final String ID = "entities_unload";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EntitiesUnloadEvent";

    private EntitiesUnload() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
