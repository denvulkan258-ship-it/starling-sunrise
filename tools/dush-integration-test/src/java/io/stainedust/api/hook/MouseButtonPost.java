package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An accepted raw button event finished dispatch, including a screen handler's early return.
 */
@SideAnnotation(Side.CLIENT)
public interface MouseButtonPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void mouseButtonPost(java.lang.Integer button, java.lang.Boolean pressed, java.lang.Integer modifiers, CallbackInfo ci);
}