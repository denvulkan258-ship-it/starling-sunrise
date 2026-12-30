package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The redstone signal the block `state` at `pos` gives on its `face`, the side that touches the block reading it: `BlockState.getDirectSignal` when `direct` (what passes through a block it touches, as a lever's does), else `getSignal`. `signal` holds vanilla's answer: change it when the block is yours (0 to 15; anything else is clamped). Asked very often, from inside the level's update, so answer from your own state: check the block first, and don't read or change the world here. When the answer changes, and once the block is placed, call `level.update_neighbors(host, pos, state, NeighbourUpdate::Neighbours)`. Authoritative servers only.
 */
public final class BlockSignal {
    public static final String ID = "block_signal";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private BlockSignal() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
