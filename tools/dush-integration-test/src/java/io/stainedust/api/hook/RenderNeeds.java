package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Asked as a frame is built and drawn: set what your mod needs in `RenderNeeds`, including entity runs and the world's depth without a shader pack.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderNeeds {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void renderNeeds(java.lang.Object needs, CallbackInfo ci);
}