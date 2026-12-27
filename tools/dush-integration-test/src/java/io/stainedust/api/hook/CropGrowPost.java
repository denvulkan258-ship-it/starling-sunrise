package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A crop-like block grew (NeoForge's `CropGrowEvent.Post`). Diverges from NeoForge: original_state is always the pre-growth state. `state` is what is at `pos` now. Sugar cane reports the new cane above it, and kelp and vines the new head, while `original_state` names the growing plant before growth. A full-age stem fires even without fruit; sugar cane fires only when adding a cane, not when only aging. Cactus and chorus report the plant's position. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface CropGrowPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void cropGrowPost(java.lang.Object dimension, java.lang.Object pos, java.lang.Object originalstate, java.lang.Object state, CallbackInfo ci);
}