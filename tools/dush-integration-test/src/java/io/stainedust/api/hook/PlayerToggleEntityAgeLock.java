package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player toggled an ageable mob's age lock with a golden dandelion, after the lock and item use changed.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerToggleEntityAgeLock {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerToggleEntityAgeLock(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, java.lang.Boolean locked, CallbackInfo ci);
}