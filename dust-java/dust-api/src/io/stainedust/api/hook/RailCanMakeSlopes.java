package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the rail `state` at `pos` may climb toward a raised rail beside it (`IBaseRailBlockExtension.canMakeSlopes`). `can` starts true, as for every vanilla rail; set false to keep it flat as it connects to its neighbours (`RailState`). Asked on an authoritative server as a rail is placed or a neighbour changes it: answer from the state and the position, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class RailCanMakeSlopes {
    public static final String ID = "rail_can_make_slopes";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private RailCanMakeSlopes() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
