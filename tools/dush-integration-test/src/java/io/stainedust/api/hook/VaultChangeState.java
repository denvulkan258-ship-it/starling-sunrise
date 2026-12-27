package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A vault at `pos` changed to `state`. Its block state is updated. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface VaultChangeState {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void vaultChangeState(java.lang.String dimension, java.lang.Object pos, java.lang.String state, CallbackInfo ci);
}