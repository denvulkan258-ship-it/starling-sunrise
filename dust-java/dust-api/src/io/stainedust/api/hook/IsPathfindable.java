package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Changes whether a path of a `PathComputationType` (`Land`, `Water` or `Air`) may go through a block state. `event.pathfindable` starts with the block's own answer. The answer depends on the state and the type alone: the game asks once per state and type when parts resolve, at world load and on every `/reload`, so path finding and spawning read the stored answer and a part cannot answer from a position, level or time. The state's `PathType` follows the `Land` answer as vanilla's does, unless the block has a type of its own (air, doors, fences, leaves, rails...): `Blocked` when it is no, else `Water` for a water state, else `Open`. `block_path_type` is asked after it.
 */
public final class IsPathfindable {
    public static final String ID = "is_pathfindable";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private IsPathfindable() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
