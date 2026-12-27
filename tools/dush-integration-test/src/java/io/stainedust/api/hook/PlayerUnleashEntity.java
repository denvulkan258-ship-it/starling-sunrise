package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player removed an entity's leash, after it was cleared.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerUnleashEntity {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerUnleashEntity(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, CallbackInfo ci);
}