package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Experience before enchantments (`IBlockExtension.getExpDrop`). First answer replaces vanilla sampling; the global break_block event may override it. Negative answers are clamped to 0; positive values are awarded as given. A panic unwinds before the answer is applied.
 */
@SideAnnotation(Side.SERVER)
public interface ExpDrop {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void expDrop(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> blockentity, java.util.Optional<java.lang.Object> breaker, java.util.Optional<java.lang.Object> tool, java.util.Optional<java.lang.Integer> experience, CallbackInfo ci);
}