package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A block at `pos` is about to fade from `from` to `to` because of melting or coral death. Set `cancel` to keep it. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BlockFade {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockFade(java.lang.Object dimension, java.lang.Object pos, java.lang.Object from, java.lang.Object to, java.lang.Boolean cancel, CallbackInfo ci);
}