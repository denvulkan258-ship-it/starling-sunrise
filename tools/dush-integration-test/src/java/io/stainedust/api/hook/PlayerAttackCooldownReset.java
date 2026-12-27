package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player reset their attack strength by swinging (`handlePunch`). The swing and reset have already happened. The player's state is not swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerAttackCooldownReset {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerAttackCooldownReset(java.math.BigInteger player, java.lang.String name, CallbackInfo ci);
}