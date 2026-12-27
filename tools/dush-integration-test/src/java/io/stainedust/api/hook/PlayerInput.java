package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest sent the server's current `PlayerInput` flags, after they were applied to the hub. The guest's state is swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerInput {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerInput(java.math.BigInteger player, java.lang.String name, java.lang.Integer flags, CallbackInfo ci);
}