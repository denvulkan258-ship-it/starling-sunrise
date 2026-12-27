package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The world is drawn (see [`WorldDrawn`]). Not called on the title screen's panorama.
 */
@SideAnnotation(Side.CLIENT)
public interface WorldDrawn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void worldDrawn(java.lang.Object world, CallbackInfo ci);
}