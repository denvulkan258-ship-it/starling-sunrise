package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After the client replaces its player on respawn or dimension change (NeoForge's `ClientPlayerNetworkEvent.Clone`). Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientPlayerClone {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientPlayerClone(java.lang.Integer oldid, java.lang.Integer newid, java.math.BigInteger uuid, java.lang.Boolean died, java.lang.Boolean dimensionchanged, CallbackInfo ci);
}