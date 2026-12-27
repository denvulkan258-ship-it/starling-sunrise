package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player added a compostable item to the composter at `pos`.
 */
@SideAnnotation(Side.SERVER)
public interface CompostItem {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void compostItem(java.lang.Object pos, java.lang.String item, CallbackInfo ci);
}