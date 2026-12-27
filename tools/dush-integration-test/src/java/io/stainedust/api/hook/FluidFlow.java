package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The current of the fluid block at `pos` (`FlowingFluid.getFlow`, the vector that pushes an entity standing in it) is about to push a player, mob, item, experience orb, armor stand or arrow. `fluid` is the fluid's id (`minecraft:water`, `minecraft:flowing_lava`...); a mod may change `flow`, so it can rotate, strengthen or still a current. It runs for each fluid block the entity touches, so keep it short. The vector the renderer reads to turn a fluid's texture is not changed. Fires on both sides, on the client's replayed ticks too, with the loop `context` of the side that ticks the entity (its registries, settings and mod list): register the mod on both, and keep the listener a pure function of its inputs so prediction and the server agree. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.BOTH)
public interface FluidFlow {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void fluidFlow(java.lang.String fluid, java.lang.Object pos, java.lang.Object flow, CallbackInfo ci);
}