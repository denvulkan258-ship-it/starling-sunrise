package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, whether lava sets fire beside the block `state` at `pos` (`LavaFluid.isFlammable`, the only reader of `BlockStateBase.ignitedByLava`), asked from its side `face`, the one that faces the air the fire would take, as lava's random tick looks for something to light. `Some(true)` lets lava light it, `Some(false)` refuses it, and left `None` the block's own flag answers, as vanilla's does (planks, wool and leaves yes; stone no). Answer only for your own blocks. The level is read-only.
 */
public final class IgnitedByLava {
    public static final String ID = "ignited_by_lava";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private IgnitedByLava() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
