package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IBlockExtension.shouldCheckWeakPower`: set `check` to decide whether indirect power is read through this block. `check` starts with vanilla's conductor answer. `direction` is the input side of the block being powered, opposite the queried block's output side. Authoritative servers only.
 */
public final class ShouldCheckWeakPower {
    public static final String ID = "should_check_weak_power";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private ShouldCheckWeakPower() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
