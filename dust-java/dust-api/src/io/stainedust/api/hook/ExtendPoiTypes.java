package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Add block states to an existing POI type (NeoForge `ExtendPoiTypesEvent`): a mod's bed to `minecraft:home`, its workstation to `minecraft:armorer`. Asked once the block registry is resolved, before any world's POI tables are built, and again on a resource reload. Build each predicate with [`StatePredicate::block`](crate::StatePredicate::block) and hand it to `event.extensions.extend(poi_type, states)`; a block predicate with no constraints means all of the block's states. The engine resolves the additions and refuses, one logged warning each naming both types, an unknown POI type and a state vanilla or an earlier addition already gives to a different type; the rest of a mod's additions still apply. A state added to the type it already has is a no-op. A tag predicate is refused: additions name blocks. A callback that panics or incurs a phase refusal contributes no predicates.
 */
public final class ExtendPoiTypes {
    public static final String ID = "extend_poi_types";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ExtendPoiTypesEvent";

    private ExtendPoiTypes() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
