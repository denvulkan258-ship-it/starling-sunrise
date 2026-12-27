package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest's fall flying state changed on the server. The change has already been applied.
 */
@SideAnnotation(Side.SERVER)
public interface EntityToggleGlide {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityToggleGlide(java.math.BigInteger player, java.lang.String name, java.lang.Boolean gliding, CallbackInfo ci);
}