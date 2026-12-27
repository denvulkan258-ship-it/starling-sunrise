package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * After the complete body of a vanilla or mod HUD layer (`RenderGuiLayerEvent.Post`). Fires once with the ID from `gui_layer_pre`, even if F1 or another condition hid the vanilla drawing, or if a wrapper omitted its previous body. Does not fire when `gui_layer_pre` cancels the layer. If the body schedules deferred subtitle paint, Post still fires in the HUD walk, not when that paint runs. Use `event.draw` to paint after the body, or `render_gui_post` for a pass after the whole HUD walk.
 */
@SideAnnotation(Side.CLIENT)
public interface GuiLayerPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void guiLayerPost(java.lang.String layer, java.lang.Object draw, CallbackInfo ci);
}