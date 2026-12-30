package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Choose the state left by removing your block. Return a state in `answer` to replace vanilla's fluid block (air when dry), or leave it unanswered. `replacement` is the state written when the listener leaves `answer` unanswered: the fluid's legacy block (air when dry, water for a waterlogged block). Only the removed block's Part is asked, on the authoritative server. The replacement must be a registered block state; an invalid answer is refused with a diagnostic and vanilla's replacement is written instead. The normal setBlock effects and flags 3 (+64 when moved by a piston) apply to the written state. The level is read-only during this call.
 */
public final class RemoveBlock {
    public static final String ID = "remove_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private RemoveBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
