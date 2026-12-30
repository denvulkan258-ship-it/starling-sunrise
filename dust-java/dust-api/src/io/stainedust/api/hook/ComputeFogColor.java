package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Computed world fog RGB, after ordinary effects and before upload. Title panoramas skip it. Only finite RGB components in 0..=1 are accepted; alpha and distances stay unchanged.
 */
public final class ComputeFogColor {
    public static final String ID = "compute_fog_color";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ComputeFogColorEvent";

    private ComputeFogColor() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
