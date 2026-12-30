package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A mob converted into another type (NeoForge's `LivingConversionEvent.Post`): `converted` replaces `entity`. Fires after the finalized new mob joined the level and before the old mob is removed, for the conversions `living_conversion_pre` tells.
 */
public final class LivingConversionPost {
    public static final String ID = "living_conversion_post";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingConversionPostEvent";

    private LivingConversionPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
