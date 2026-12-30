package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player stopped digging `pos` before the block broke, after the server cleared the dig and sent the block back to the client. The player's state is not swapped in.
 */
public final class BlockDamageAbort {
    public static final String ID = "block_damage_abort";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockDamageAbortEvent";

    private BlockDamageAbort() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
