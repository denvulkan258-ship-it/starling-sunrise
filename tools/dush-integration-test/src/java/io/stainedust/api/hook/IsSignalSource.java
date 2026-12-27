package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockState.isSignalSource`: set `source` for a block of yours that gives a signal, so redstone wire beside it connects to it. Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface IsSignalSource {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void isSignalSource(java.lang.Object state, java.lang.Boolean source, CallbackInfo ci);
}