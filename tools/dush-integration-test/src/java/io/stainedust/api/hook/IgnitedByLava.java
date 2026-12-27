package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, whether lava sets fire beside the block `state` at `pos` (`LavaFluid.isFlammable`, the only reader of `BlockStateBase.ignitedByLava`), asked from its side `face`, the one that faces the air the fire would take, as lava's random tick looks for something to light. `Some(true)` lets lava light it, `Some(false)` refuses it, and left `None` the block's own flag answers, as vanilla's does (planks, wool and leaves yes; stone no). Answer only for your own blocks. The level is read-only.
 */
@SideAnnotation(Side.SERVER)
public interface IgnitedByLava {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void ignitedByLava(java.lang.Object dimension, java.lang.Object state, java.lang.Object pos, java.lang.Object face, java.util.Optional<java.lang.Boolean> ignites, CallbackInfo ci);
}