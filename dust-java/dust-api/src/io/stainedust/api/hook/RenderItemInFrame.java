package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a visible item frame's item or map is drawn. Cancel hides the item, not the frame.
 */
public final class RenderItemInFrame {
    public static final String ID = "render_item_in_frame";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderItemInFrameEvent";

    private RenderItemInFrame() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
