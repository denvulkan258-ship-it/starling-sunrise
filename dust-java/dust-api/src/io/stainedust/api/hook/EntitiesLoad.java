package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Entities from `chunk` finished loading into the server world. `count` is the number of saved entity records read. This is an entity-storage notice; the terrain need not be loaded for the same column.
 */
public final class EntitiesLoad {
    public static final String ID = "entities_load";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EntitiesLoadEvent";

    private EntitiesLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
