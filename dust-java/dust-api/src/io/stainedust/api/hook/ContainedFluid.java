package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The fluid a stack of a mod's own container item holds, as its `neoforge:fluid_container` item model draws it (`FluidUtil.getFirstStackContained`): `fluid` arrives `None` (holds none); set it to the fluid's key, taken once at registration with `r.fluid_key`. Asked on the client each time a stack of an item outside `minecraft:` is drawn through a fluid container model; vanilla's items keep their own answer and never ask. A fluid with no look in an item draws the missing texture; a key no fluid is registered under draws the stack as holding none, and the game logs it once per item. Answer from the stack alone, and fast.
 */
public final class ContainedFluid {
    public static final String ID = "contained_fluid";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:ContainedFluidEvent";

    private ContainedFluid() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
