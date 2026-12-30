package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Experience before enchantments (`IBlockExtension.getExpDrop`). First answer replaces vanilla sampling; the global break_block event may override it. Negative answers are clamped to 0; positive values are awarded as given. A panic unwinds before the answer is applied.
 */
public final class ExpDrop {
    public static final String ID = "exp_drop";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:ExpDropEvent";

    private ExpDrop() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
