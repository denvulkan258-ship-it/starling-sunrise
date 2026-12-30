package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The current of the fluid block at `pos` (`FlowingFluid.getFlow`, the vector that pushes an entity standing in it) is about to push a player, mob, item, experience orb, armor stand or arrow. `fluid` is the fluid's id (`minecraft:water`, `minecraft:flowing_lava`...); a mod may change `flow`, so it can rotate, strengthen or still a current. It runs for each fluid block the entity touches, so keep it short. The vector the renderer reads to turn a fluid's texture is not changed. Fires on both sides, on the client's replayed ticks too, with the loop `context` of the side that ticks the entity (its registries, settings and mod list): register the mod on both, and keep the listener a pure function of its inputs so prediction and the server agree. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
public final class FluidFlow {
    public static final String ID = "fluid_flow";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FluidFlowEvent";

    private FluidFlow() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
