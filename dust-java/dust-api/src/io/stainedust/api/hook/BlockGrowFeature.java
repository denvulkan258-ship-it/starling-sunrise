package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A sapling, azalea, mushroom or fungus at `pos` is about to grow into the configured `feature`, `None` when vanilla has none to place (a lone dark oak sapling). Set `cancel`, or `feature` to `None`, to keep the block; set `feature` to another key to grow that one. Server-side. Draw from the level's live stream with `host.with_random(|rng| rng.next_int_bound(bound))`.
 */
public final class BlockGrowFeature {
    public static final String ID = "block_grow_feature";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockGrowFeatureEvent";

    private BlockGrowFeature() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
