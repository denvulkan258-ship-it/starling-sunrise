package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A furnace at `pos` began cooking `item` (its cooking timer advanced from zero). Server-side.
 */
public final class FurnaceStartSmelt {
    public static final String ID = "furnace_start_smelt";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FurnaceStartSmeltEvent";

    private FurnaceStartSmelt() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
