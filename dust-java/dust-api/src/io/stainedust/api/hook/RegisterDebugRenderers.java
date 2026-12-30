package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Collect world-space debug renderers at each client renderer-list refresh (NeoForge's `RegisterDebugRenderersEvent`). Push `DebugRenderer::new(draw)` for each renderer that should run until the next refresh. Use `event.is_debug_entry_enabled(id)` to gate a renderer on a vanilla or startup `DebugEntry` switch, or push unconditionally.
 */
public final class RegisterDebugRenderers {
    public static final String ID = "register_debug_renderers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterDebugRenderersEvent";

    private RegisterDebugRenderers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
