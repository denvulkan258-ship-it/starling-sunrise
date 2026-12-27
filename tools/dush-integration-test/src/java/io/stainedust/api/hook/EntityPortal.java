package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server entity finished its portal wait and is beginning to leave `dimension` through `pos`. The destination follows the portal rules.
 */
@SideAnnotation(Side.SERVER)
public interface EntityPortal {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityPortal(java.lang.String dimension, java.lang.Integer entity, java.lang.Object pos, CallbackInfo ci);
}