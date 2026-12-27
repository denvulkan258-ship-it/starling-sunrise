package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A fluid source at `pos` (`state`) is about to count towards turning the flowing fluid beside it into a source (NeoForge's `CreateFluidSourceEvent`, `FlowingFluid.getNewLiquid`): two counted sources beside a block over a solid block or a source make it one. Asked for each horizontal neighbour source, whenever the game works out a block's new fluid, spread checks included: answer fast. `can_convert` starts as the fluid's rule (`water_source_conversion` or `lava_source_conversion`). Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface CreateFluidSource {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void createFluidSource(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Boolean canconvert, CallbackInfo ci);
}