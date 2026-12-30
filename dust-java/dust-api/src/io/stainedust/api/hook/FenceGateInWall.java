package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether `state`, the neighbour of a fence gate, counts as a wall for that gate's `in_wall` property (`FenceGateBlock.isWall`). Asked of the neighbour's block part, on placement and horizontal shape updates on both sides. `Some(true)` lowers the gate, `Some(false)` rejects this neighbour, and `None` keeps vanilla's `minecraft:walls` tag check. This does not change wall connections or pathfinding. Answer from the state alone; the host is read-only.
 */
public final class FenceGateInWall {
    public static final String ID = "fence_gate_in_wall";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private FenceGateInWall() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
