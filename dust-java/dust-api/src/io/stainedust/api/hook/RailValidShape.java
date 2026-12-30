package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the rail `state` may take `shape` (`IBaseRailBlockExtension.isValidRailShape`), asked as it connects to its neighbours (`RailState`) before the shape is written. `valid` starts true when the rail's `shape` property has that value; set false to refuse it, and the rail keeps its current shape. A part can't make valid a shape the property lacks. Asked on an authoritative server: answer from the state and the shape, without touching the world. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class RailValidShape {
    public static final String ID = "rail_valid_shape";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private RailValidShape() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
