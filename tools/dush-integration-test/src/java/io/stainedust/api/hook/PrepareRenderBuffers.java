package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Prepare geometry and update retained instance data before pass-bearing world stages execute (NeoForge 26.3's `PrepareRenderBuffersEvent`, vanilla `LevelRenderer.prepareTranslucents`). Runs before a classic shader pack's sky or celestial work; `AfterSky` is not a preparation hook. Client-only, noncancellable. `view` lends the frame's camera, world partial tick, game time, improved-transparency state and visible sections.
 */
@SideAnnotation(Side.CLIENT)
public interface PrepareRenderBuffers {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void prepareRenderBuffers(java.lang.Object view, java.lang.Object context, CallbackInfo ci);
}