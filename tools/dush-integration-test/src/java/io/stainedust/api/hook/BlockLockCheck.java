package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A guest's block inventory lock check at `pos`. `locked` is the vanilla result and may be changed. The guest's state is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface BlockLockCheck {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockLockCheck(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Boolean locked, CallbackInfo ci);
}