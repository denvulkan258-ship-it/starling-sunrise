package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A furnace at `pos` consumed fuel and began or resumed burning it. `fuel` is the item consumed from its fuel slot. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface FurnaceBurn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void furnaceBurn(java.lang.Object pos, java.lang.String fuel, CallbackInfo ci);
}