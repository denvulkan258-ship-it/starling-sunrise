package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * How a mod's world fluid flows at `pos`, starting from what it declared (NeoForge's `BaseFlowingFluid` and `FluidType` getters: `getTickDelay`, `getDropOff`, `getSlopeFindDistance`, `canConvertToSource`). `fluid` is the id it was declared with. Asked for every flow step and every cell a spread looks at: answer fast. Answers take NeoForge's domain, any `int`, except a negative `drop_off`, which is refused (the declared value stands) because the level a spread computes must stay within `FlowingFluid.LEVEL`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FluidRules {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void fluidRules(java.lang.Object dimension, java.lang.Object pos, java.lang.String fluid, java.lang.Integer tickdelay, java.lang.Integer dropoff, java.lang.Integer slopefinddistance, java.lang.Boolean convertstosource, CallbackInfo ci);
}