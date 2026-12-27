package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Collect world-space debug renderers at each client renderer-list refresh (NeoForge's `RegisterDebugRenderersEvent`). Push `DebugRenderer::new(draw)` for each renderer that should run until the next refresh. Use `event.is_debug_entry_enabled(id)` to gate a renderer on a vanilla or startup `DebugEntry` switch, or push unconditionally.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterDebugRenderers {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerDebugRenderers(java.lang.Object entries, java.util.List<java.lang.Object> renderers, CallbackInfo ci);
}