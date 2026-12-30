package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A flowing fluid at `pos` is about to change level. `fluid` is `water` or `lava`; the levels are 0 through 8. Set `cancel` to keep the old level. Server-side.
 */
public final class FluidLevelChange {
    public static final String ID = "fluid_level_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FluidLevelChangeEvent";

    private FluidLevelChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
