package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Name tag visibility and optional replacement text.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderNameTagCanRender {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderNameTagCanRender(java.lang.Integer entityid, java.lang.String kind, java.lang.Boolean vanillavisible, java.lang.Boolean visible, java.util.Optional<java.lang.String> text, CallbackInfo ci);
}