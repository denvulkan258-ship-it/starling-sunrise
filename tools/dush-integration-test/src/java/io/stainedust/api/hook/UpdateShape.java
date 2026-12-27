package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An authoritative server is about to compute the state the block `state` at `pos` takes now that its neighbour in `direction` is `neighbour` (`BlockBehaviour.updateShape`). `state` may not be in the world yet (a piston landing it): decide from `state`, not from the block at `pos`. Answer only for your own blocks: put the new state in `new` (`state` keeps the block as it is; air breaks it, with its drops, on a neighbour update) and the block's own `updateShape` doesn't run, nor the ticks it would schedule. The level is read-only, as vanilla's `LevelReader`; ticks go through `native_schedule_block_tick` and `native_schedule_fluid_tick` with `ticks` (`ScheduledTickAccess`). It runs often, at least six times per `setBlock` that updates shapes (more for redstone wire's diagonals and knock-on updates): keep it short. A disabled owner's subscribed update keeps the input state instead of running the template.
 */
@SideAnnotation(Side.SERVER)
public interface UpdateShape {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void updateShape(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object direction, java.lang.Object neighbourpos, java.lang.Object neighbour, java.util.Optional<java.lang.Object> _new, java.lang.Object ticks, CallbackInfo ci);
}