package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register emissive overlay sprite pairs (`EmissiveSpriteRegistration`) at client startup and on every resource reload, before terrain baking finishes. Call `event.register(pair)` with typed base and overlay `Identifier`s; per-pixel alpha in the overlay marks full-bright material over the base sprite without illuminating surrounding blocks or changing gameplay light. Resolved pairs stay bound to the loaded render-asset generation until the next reload and share the GPU emissive uniform table with OptiFine overlays.
 */
@SideAnnotation(Side.CLIENT)
public interface Emissive {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void emissive(java.util.List<java.lang.Object> layers, CallbackInfo ci);
}