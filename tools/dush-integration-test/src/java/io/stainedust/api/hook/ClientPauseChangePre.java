package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ClientPauseChangeEvent.Pre`: cancel a proposed pause change.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientPauseChangePre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void clientPauseChangePre(java.lang.Boolean paused, java.lang.Boolean cancel, CallbackInfo ci);
}