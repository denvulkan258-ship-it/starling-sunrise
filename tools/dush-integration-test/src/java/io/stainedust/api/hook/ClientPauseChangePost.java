package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ClientPauseChangeEvent.Post`: the pause state changed.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientPauseChangePost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientPauseChangePost(java.lang.Boolean paused, CallbackInfo ci);
}