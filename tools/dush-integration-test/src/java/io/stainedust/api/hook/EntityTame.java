package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob became tamed after its owner and persistent state were set.
 */
@SideAnnotation(Side.SERVER)
public interface EntityTame {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityTame(java.lang.Integer entity, java.lang.String kind, java.util.Optional<java.math.BigInteger> owner, CallbackInfo ci);
}