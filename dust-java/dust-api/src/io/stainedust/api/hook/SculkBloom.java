package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A sculk catalyst at `pos` has begun blooming after taking experience. The catalyst block state has changed. Server-side.
 */
public final class SculkBloom {
    public static final String ID = "sculk_bloom";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SculkBloomEvent";

    private SculkBloom() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
