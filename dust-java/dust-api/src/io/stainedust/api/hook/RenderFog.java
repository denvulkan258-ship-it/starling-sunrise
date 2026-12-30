package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Final world fog, after the computed color hook, ordinary calculations and Sunrise's fog option, before upload. Title panoramas skip it. Invalid color or distance values retain the original whole fog.
 */
public final class RenderFog {
    public static final String ID = "render_fog";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderFogEvent";

    private RenderFog() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
