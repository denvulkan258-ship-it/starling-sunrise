package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Precipitation is about to form ice or place or thicken snow at `pos`. `from` and `to` are block state IDs. Set `cancel` to keep the old state. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BlockForm {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockForm(java.lang.Object dimension, java.lang.Object pos, java.lang.Object from, java.lang.Object to, java.lang.Boolean cancel, CallbackInfo ci);
}