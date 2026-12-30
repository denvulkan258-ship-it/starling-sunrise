package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Liquid at `liquid_pos` is about to place `state` at `pos`. Set `cancel` to prevent placement or change `new_state` to replace it. Server-side.
 */
public final class FluidPlaceBlock {
    public static final String ID = "fluid_place_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FluidPlaceBlockEvent";

    private FluidPlaceBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
