package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the rail `state` at `pos` may make corners (`IBaseRailBlockExtension.isFlexibleRail`). `flexible` starts true for a plain rail and false for the straight ones (powered, detector, activator); set false to keep it straight at a junction. Asked on an authoritative server as the rail and its neighbours connect (`RailState`): answer from the state and the position, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class RailFlexible {
    public static final String ID = "rail_flexible";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private RailFlexible() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
