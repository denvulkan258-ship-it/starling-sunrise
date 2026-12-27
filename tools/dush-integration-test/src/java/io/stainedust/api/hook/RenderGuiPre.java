package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before the in-world HUD layer walk (NeoForge's `RenderGuiEvent.Pre`), including under F1. Return `Flow::Cancel` to skip the walk (including layer Pre and Post), `render_gui_post` and the HUD chat layer. Focused chat is drawn by its screen, not the layer walk. Toasts draw after the active screen or overlay and are outside this veto. F1 hides ordinary toasts and audio stream failure notices, but not other callback error toasts. Fires before Options over a world. Does not fire during replay or when a server dialog or the connection screen covers the world HUD. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderGuiPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void renderGuiPre(java.lang.Boolean canceled, CallbackInfo ci);
}