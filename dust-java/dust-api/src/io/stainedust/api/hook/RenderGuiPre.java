package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before the in-world HUD layer walk (NeoForge's `RenderGuiEvent.Pre`), including under F1. Return `Flow::Cancel` to skip the walk (including layer Pre and Post), `render_gui_post` and the HUD chat layer. Focused chat is drawn by its screen, not the layer walk. Toasts draw after the active screen or overlay and are outside this veto. F1 hides ordinary toasts and audio stream failure notices, but not other callback error toasts. Fires before Options over a world. Does not fire during replay or when a server dialog or the connection screen covers the world HUD. Client-side.
 */
public final class RenderGuiPre {
    public static final String ID = "render_gui_pre";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private RenderGuiPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
