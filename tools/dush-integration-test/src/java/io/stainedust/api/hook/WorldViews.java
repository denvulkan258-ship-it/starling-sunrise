package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Asked once as each frame is built (not on the title screen's panorama): push the world views (see [`WorldView`]) your mod wants drawn this frame, each parent before the views seen in it. The world is drawn again from each one's camera into a target of its own.
 */
@SideAnnotation(Side.CLIENT)
public interface WorldViews {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void worldViews(java.lang.Object views, CallbackInfo ci);
}