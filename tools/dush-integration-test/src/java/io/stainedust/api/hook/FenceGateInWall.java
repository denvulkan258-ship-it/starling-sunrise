package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether `state`, the neighbour of a fence gate, counts as a wall for that gate's `in_wall` property (`FenceGateBlock.isWall`). Asked of the neighbour's block part, on placement and horizontal shape updates on both sides. `Some(true)` lowers the gate, `Some(false)` rejects this neighbour, and `None` keeps vanilla's `minecraft:walls` tag check. This does not change wall connections or pathfinding. Answer from the state alone; the host is read-only.
 */
@SideAnnotation(Side.BOTH)
public interface FenceGateInWall {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void fenceGateInWall(java.lang.Object state, java.util.Optional<java.lang.Boolean> answer, CallbackInfo ci);
}