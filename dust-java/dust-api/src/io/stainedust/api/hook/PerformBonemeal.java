package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BonemealableBlock.performBonemeal` for a block that answered `is_valid_bonemeal_target` and whose `is_bonemeal_success` said yes: grow it here, `state` its state at `pos`. The meal is used up either way. Change the block with `LevelWriteHost::set_block_property`, and schedule with `LevelTicksHost::schedule_block_tick`. Authoritative servers only.
 */
public final class PerformBonemeal {
    public static final String ID = "perform_bonemeal";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private PerformBonemeal() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
