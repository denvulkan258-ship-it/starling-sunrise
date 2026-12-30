package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * How a mod's world fluid flows at `pos`, starting from what it declared (NeoForge's `BaseFlowingFluid` and `FluidType` getters: `getTickDelay`, `getDropOff`, `getSlopeFindDistance`, `canConvertToSource`). `fluid` is the id it was declared with. Asked for every flow step and every cell a spread looks at: answer fast. Answers take NeoForge's domain, any `int`, except a negative `drop_off`, which is refused (the declared value stands) because the level a spread computes must stay within `FlowingFluid.LEVEL`. Server-side.
 */
public final class FluidRules {
    public static final String ID = "fluid_rules";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "FluidPart";
    public static final String EVENT = "event:FluidRulesEvent";

    private FluidRules() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
