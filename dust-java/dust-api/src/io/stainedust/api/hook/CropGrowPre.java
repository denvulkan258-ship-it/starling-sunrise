package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A crop-like block at `pos` is about to grow on a random tick (NeoForge's `CropGrowEvent.Pre`): crops, stems, nether wart, cocoa, sweet berries and bamboo at their own position; cactus and chorus flowers at the block above; sugar cane at its own position; kelp, weeping and twisting vines and cave vines at the block they grow into. `state` is the growing block. Leave `result` at `Default` for vanilla's own chance, or set `True` to grow now or `False` to stop it (`DO_NOT_GROW`). Vanilla's random roll is drawn either way, in vanilla's order. Server-side.
 */
public final class CropGrowPre {
    public static final String ID = "crop_grow_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CropGrowPreEvent";

    private CropGrowPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
