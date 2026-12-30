package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Prepare geometry and update retained instance data before pass-bearing world stages execute (NeoForge 26.3's `PrepareRenderBuffersEvent`, vanilla `LevelRenderer.prepareTranslucents`). Runs before a classic shader pack's sky or celestial work; `AfterSky` is not a preparation hook. Client-only, noncancellable. `view` lends the frame's camera, world partial tick, game time, improved-transparency state and visible sections.
 */
public final class PrepareRenderBuffers {
    public static final String ID = "prepare_render_buffers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PrepareRenderBuffersEvent";

    private PrepareRenderBuffers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
