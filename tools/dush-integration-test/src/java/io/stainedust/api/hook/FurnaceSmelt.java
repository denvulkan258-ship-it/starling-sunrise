package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A furnace finished smelting `item` into `result` at `pos`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FurnaceSmelt {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void furnaceSmelt(java.lang.Object pos, java.lang.String item, java.lang.String result, CallbackInfo ci);
}