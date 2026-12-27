package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A furnace at `pos` began cooking `item` (its cooking timer advanced from zero). Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FurnaceStartSmelt {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void furnaceStartSmelt(java.lang.Object pos, java.lang.String item, CallbackInfo ci);
}