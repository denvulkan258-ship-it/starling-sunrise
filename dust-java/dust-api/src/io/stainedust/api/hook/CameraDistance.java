package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Final scaled third-person camera distance, before visual-shape collision clipping. `entity` includes its living scale/distance and optional mount scale/distance. Only finite requests in 0..=1024 blocks replace the vanilla distance.
 */
public final class CameraDistance {
    public static final String ID = "camera_distance";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CameraDistanceEvent";

    private CameraDistance() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
