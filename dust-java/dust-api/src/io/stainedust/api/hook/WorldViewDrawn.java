package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A world view is drawn (see [`WorldViewDrawn`]): once per view taken this frame, after the frame's world and before [`world_drawn`], the views seen in a view (its `parent`, one `nesting_depth` deeper) before it.
 */
public final class WorldViewDrawn {
    public static final String ID = "world_view_drawn";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private WorldViewDrawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
