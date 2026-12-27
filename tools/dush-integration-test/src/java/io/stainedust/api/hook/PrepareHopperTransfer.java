package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A hopper at `pos` began an item transfer attempt. This runs after its cooldown and enabled checks, before pushing or pulling any items. Server-side, including the single-player server.
 */
@SideAnnotation(Side.SERVER)
public interface PrepareHopperTransfer {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void prepareHopperTransfer(java.lang.Object pos, CallbackInfo ci);
}