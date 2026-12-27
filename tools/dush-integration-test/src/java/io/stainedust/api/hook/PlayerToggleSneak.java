package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest's client changed sneaking in its player input packet, after the hub applied the new state. The guest's state is swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerToggleSneak {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerToggleSneak(java.math.BigInteger player, java.lang.String name, java.lang.Boolean sneaking, CallbackInfo ci);
}