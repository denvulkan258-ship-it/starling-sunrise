package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a visible item frame's item or map is drawn. Cancel hides the item, not the frame.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderItemInFrame {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void renderItemInFrame(java.lang.Integer entityid, java.lang.Object pos, java.lang.Object stack, java.lang.Boolean canceled, CallbackInfo ci);
}