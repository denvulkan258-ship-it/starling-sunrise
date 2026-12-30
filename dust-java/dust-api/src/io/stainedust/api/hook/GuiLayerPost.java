package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After the complete body of a vanilla or mod HUD layer (`RenderGuiLayerEvent.Post`). Fires once with the ID from `gui_layer_pre`, even if F1 or another condition hid the vanilla drawing, or if a wrapper omitted its previous body. Does not fire when `gui_layer_pre` cancels the layer. If the body schedules deferred subtitle paint, Post still fires in the HUD walk, not when that paint runs. Use `event.draw` to paint after the body, or `render_gui_post` for a pass after the whole HUD walk.
 */
public final class GuiLayerPost {
    public static final String ID = "gui_layer_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:GuiLayerPostEvent";

    private GuiLayerPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
