package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Raw mouse button input on any screen, before dispatch; cancel skips dispatch and Post. Button/modifiers use the same GLFW encoding as screen hooks. Synthetic clicks skip it.
 */
@SideAnnotation(Side.CLIENT)
public interface MouseButtonPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void mouseButtonPre(java.lang.Integer button, java.lang.Boolean pressed, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}