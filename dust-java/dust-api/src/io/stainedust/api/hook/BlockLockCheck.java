package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A guest's block inventory lock check at `pos`. `locked` is the vanilla result and may be changed. The guest's state is not swapped in.
 */
public final class BlockLockCheck {
    public static final String ID = "block_lock_check";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockLockCheckEvent";

    private BlockLockCheck() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
