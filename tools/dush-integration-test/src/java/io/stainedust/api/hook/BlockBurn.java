package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, fire is about to burn the block at `pos` away. Set `cancel` to keep that block.
 */
@SideAnnotation(Side.SERVER)
public interface BlockBurn {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockBurn(java.lang.Object dimension, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}