package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The map decoration types a mod adds (NeoForge's `RegisterEvent` for `Registries.MAP_DECORATION_TYPE`): call `event.register(decoration)` with a `MapDecorationType` per type. Asked once at startup on every side.
 */
public final class MapDecorationTypes {
    public static final String ID = "map_decoration_types";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MapDecorationTypesEvent";

    private MapDecorationTypes() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
