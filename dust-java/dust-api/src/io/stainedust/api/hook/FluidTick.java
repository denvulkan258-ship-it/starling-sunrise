package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The fluid at `pos` is about to run its scheduled tick (`FlowingFluid.tick`). `fluid` is `water`, `lava` or a mod fluid's id. Set `cancel` and the tick does nothing at all: no level change, no spreading and no new tick. For a mod that simulates a fluid itself; `fluid_level_change` and `block_spread` still ask about each change of a tick that runs. A cancelled tick schedules nothing; a mod taking over must re-schedule itself. It's asked once per tick, so keep it cheap. Server-side.
 */
public final class FluidTick {
    public static final String ID = "fluid_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FluidTickEvent";

    private FluidTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
