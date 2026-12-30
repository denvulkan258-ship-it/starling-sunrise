package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An authoritative server's `ServerLevel.tickBlock` is about to run a due scheduled tick of the block `state` at `pos` (`BlockState.tick`): the block is still the one the tick was scheduled for. Change the block with `LevelWriteHost::set_block_property` and set `handled` to skip the block's own tick; a block changed without `handled` takes its own tick as it is now, if it is still the tick's block. If the block's owner subscribes and is disabled, the occurrence is held before dispatch, including for any enabled Parts attached to the block. Once re-enabled, the held occurrence is dispatched once with its original deadline, priority and order.
 */
public final class TickBlock {
    public static final String ID = "tick_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private TickBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
