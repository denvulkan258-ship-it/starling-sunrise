package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A world view is drawn (see [`WorldViewDrawn`]): once per view taken this frame, after the frame's world and before [`world_drawn`], the views seen in a view (its `parent`, one `nesting_depth` deeper) before it.
 */
@SideAnnotation(Side.CLIENT)
public interface WorldViewDrawn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void worldViewDrawn(java.lang.Object view, CallbackInfo ci);
}