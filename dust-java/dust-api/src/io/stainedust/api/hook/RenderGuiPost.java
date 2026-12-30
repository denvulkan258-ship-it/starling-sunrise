package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After the complete in-world HUD layer walk (NeoForge's `RenderGuiEvent.Post`), including under F1, and before screens, toasts, debug overlays and IME draw. Use `event.draw` to draw in GUI pixels and `ClientHost::hud_layer_bounds` to read the clipped bounds of earlier layers (e.g. `"minecraft:effects"`). Use `ClientHost::debug_overlay_visible()` to leave room for the debug overlay. Skipped during replay, when there is no in-world HUD pass, or when a mod cancels `render_gui_pre`. A panicking listener's drawing is discarded. Client-side.
 */
public final class RenderGuiPost {
    public static final String ID = "render_gui_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderGuiPostEvent";

    private RenderGuiPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
