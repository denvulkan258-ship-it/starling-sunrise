package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A smithing result was prepared for a server player at `pos`. Change it before it is sent.
 */
@SideAnnotation(Side.SERVER)
public interface PrepareSmithing {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void prepareSmithing(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.util.Optional<java.lang.Object> result, CallbackInfo ci);
}