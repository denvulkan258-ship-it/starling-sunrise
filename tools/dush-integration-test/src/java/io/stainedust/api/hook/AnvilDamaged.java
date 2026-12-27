package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An anvil at `pos` took damage, changing its block from `from` to `to`. `to` is air when the anvil broke. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface AnvilDamaged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void anvilDamaged(java.lang.String dimension, java.lang.Object pos, java.lang.String from, java.lang.String to, CallbackInfo ci);
}