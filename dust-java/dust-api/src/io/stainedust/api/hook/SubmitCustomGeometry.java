package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Submit unlit geometry after particle submission, before opaque rendering (NeoForge 26.3 `SubmitCustomGeometryEvent`, vanilla `LevelRenderer.submitFeatures`). Client-only, noncancellable. `view` lends the frame's `Camera`, world partial tick, game time, improved-transparency state and visible `RenderableSection` slice. Submit from extracted state.
 */
public final class SubmitCustomGeometry {
    public static final String ID = "submit_custom_geometry";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SubmitCustomGeometryEvent";

    private SubmitCustomGeometry() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
