package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Gameplay scrolling after accumulation, before hotbar/spectator handling. `scroll` is scaled x/y, `accumulated` whole x/y steps, `buttons` left/middle/right, and `cursor` the GUI position. Cancel skips gameplay scrolling.
 */
@SideAnnotation(Side.CLIENT)
public interface MouseScrolling {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void mouseScrolling(java.lang.Object scroll, java.lang.Object accumulated, java.lang.Object buttons, java.lang.Object cursor, java.lang.Integer modifiers, java.lang.Boolean canceled, CallbackInfo ci);
}