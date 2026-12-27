package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The fluid at `pos` is about to run its scheduled tick (`FlowingFluid.tick`). `fluid` is `water`, `lava` or a mod fluid's id. Set `cancel` and the tick does nothing at all: no level change, no spreading and no new tick. For a mod that simulates a fluid itself; `fluid_level_change` and `block_spread` still ask about each change of a tick that runs. A cancelled tick schedules nothing; a mod taking over must re-schedule itself. It's asked once per tick, so keep it cheap. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FluidTick {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void fluidTick(java.lang.Object dimension, java.lang.Object pos, java.lang.String fluid, java.lang.Boolean cancel, CallbackInfo ci);
}