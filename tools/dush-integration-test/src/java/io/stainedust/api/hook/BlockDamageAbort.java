package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player stopped digging `pos` before the block broke, after the server cleared the dig and sent the block back to the client. The player's state is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface BlockDamageAbort {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockDamageAbort(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, CallbackInfo ci);
}