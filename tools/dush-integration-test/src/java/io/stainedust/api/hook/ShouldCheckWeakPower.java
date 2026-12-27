package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IBlockExtension.shouldCheckWeakPower`: set `check` to decide whether indirect power is read through this block. `check` starts with vanilla's conductor answer. `direction` is the input side of the block being powered, opposite the queried block's output side. Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface ShouldCheckWeakPower {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void shouldCheckWeakPower(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object direction, java.lang.Boolean check, CallbackInfo ci);
}