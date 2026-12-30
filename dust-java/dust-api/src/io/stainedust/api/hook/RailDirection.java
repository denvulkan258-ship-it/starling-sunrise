package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The track the rail `state` at `pos` lays for `cart` (`IBaseRailBlockExtension.getRailDirection`), so a switch track or a one-way rail can turn a cart differently from its stored shape. `shape` starts at the rail's `shape` property. `cart` is the minecart moving on it, or `None` when the rail asks for itself: as it connects to its neighbours (`RailState`) and as a minecart item is placed on it. The cart's movement asks wherever it reads the track under it. Asked on both sides, since a client predicts its own cart's motion: register the mod on both and answer the same on each, from the level host and the event alone. With no part attached to the state, the cost is one table lookup per rail read. Diverges from upstream: new hook.
 */
public final class RailDirection {
    public static final String ID = "rail_direction";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:RailDirectionEvent";

    private RailDirection() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
