package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A vehicle is about to take damage from a player's attack. `kind` is `boat` or the minecart type; mods may change `damage` or set `cancel` to leave its damage and wobble unchanged. The attack itself still completes. Server-side.
 */
public final class VehicleDamage {
    public static final String ID = "vehicle_damage";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:VehicleDamageEvent";

    private VehicleDamage() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
