package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A fluid source at `pos` (`state`) is about to count towards turning the flowing fluid beside it into a source (NeoForge's `CreateFluidSourceEvent`, `FlowingFluid.getNewLiquid`): two counted sources beside a block over a solid block or a source make it one. Asked for each horizontal neighbour source, whenever the game works out a block's new fluid, spread checks included: answer fast. `can_convert` starts as the fluid's rule (`water_source_conversion` or `lava_source_conversion`). Server-side.
 */
public final class CreateFluidSource {
    public static final String ID = "create_fluid_source";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private CreateFluidSource() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
