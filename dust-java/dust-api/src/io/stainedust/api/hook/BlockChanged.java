package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An authoritative server committed a changed state through `Level.setBlock`. The world contains `new`; block side effects and neighbour updates follow. `flags` are the [`BlockUpdateFlags`](crate::BlockUpdateFlags) applied to the write that reached the level, not to any intermediate changes staged in a transaction. `KNOWN_SHAPE` skips the neighbour shape passes, not this notice. Each listener gets its own event.
 */
public final class BlockChanged {
    public static final String ID = "block_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private BlockChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
