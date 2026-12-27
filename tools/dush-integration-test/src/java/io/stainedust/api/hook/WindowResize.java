package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After a window resize or applying a changed GUI scale, fullscreen, or Unicode font setting. `width` and `height` are physical pixels; `gui_width` and `gui_height` are scaled GUI pixels. Fires only when physical or scaled dimensions change.
 */
@SideAnnotation(Side.CLIENT)
public interface WindowResize {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void windowResize(java.lang.Integer width, java.lang.Integer height, java.lang.Integer guiwidth, java.lang.Integer guiheight, CallbackInfo ci);
}