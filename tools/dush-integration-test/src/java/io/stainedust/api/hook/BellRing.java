package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, a bell at `pos` is about to ring. Set `cancel` to stop the ring and its raider reveal.
 */
@SideAnnotation(Side.SERVER)
public interface BellRing {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void bellRing(java.lang.Object dimension, java.util.Optional<java.math.BigInteger> player, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}