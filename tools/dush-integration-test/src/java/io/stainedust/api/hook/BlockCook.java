package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A block finished cooking `item` into `result` at `pos`.
 */
@SideAnnotation(Side.SERVER)
public interface BlockCook {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockCook(java.lang.Object pos, java.lang.String item, java.lang.String result, CallbackInfo ci);
}