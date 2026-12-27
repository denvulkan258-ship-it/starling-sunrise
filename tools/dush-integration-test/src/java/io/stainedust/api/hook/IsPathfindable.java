package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Changes whether a path of a `PathComputationType` (`Land`, `Water` or `Air`) may go through a block state. `event.pathfindable` starts with the block's own answer. The answer depends on the state and the type alone: the game asks once per state and type when parts resolve, at world load and on every `/reload`, so path finding and spawning read the stored answer and a part cannot answer from a position, level or time. The state's `PathType` follows the `Land` answer as vanilla's does, unless the block has a type of its own (air, doors, fences, leaves, rails...): `Blocked` when it is no, else `Water` for a water state, else `Open`. `block_path_type` is asked after it.
 */
@SideAnnotation(Side.SERVER)
public interface IsPathfindable {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void isPathfindable(java.lang.Object state, java.lang.Object kind, java.lang.Boolean pathfindable, CallbackInfo ci);
}