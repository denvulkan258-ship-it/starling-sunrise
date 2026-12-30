package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A crop-like block grew (NeoForge's `CropGrowEvent.Post`). Diverges from NeoForge: original_state is always the pre-growth state. `state` is what is at `pos` now. Sugar cane reports the new cane above it, and kelp and vines the new head, while `original_state` names the growing plant before growth. A full-age stem fires even without fruit; sugar cane fires only when adding a cane, not when only aging. Cactus and chorus report the plant's position. Server-side.
 */
public final class CropGrowPost {
    public static final String ID = "crop_grow_post";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private CropGrowPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
