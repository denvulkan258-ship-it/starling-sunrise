package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockState.hasAnalogOutputSignal`: set `output` for a block of yours that comparators read (how full or far along it is, as a composter's level), so they ask `analog_output`. Asked from inside the level's update: answer from `state` alone. Authoritative servers only.
 */
public final class HasAnalogOutput {
    public static final String ID = "has_analog_output";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private HasAnalogOutput() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
