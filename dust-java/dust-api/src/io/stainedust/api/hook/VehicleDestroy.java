package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A boat or minecart is about to be destroyed at `pos`. TNT minecarts that prime instead of breaking are not heard. Server-side.
 */
public final class VehicleDestroy {
    public static final String ID = "vehicle_destroy";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:VehicleDestroyEvent";

    private VehicleDestroy() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
