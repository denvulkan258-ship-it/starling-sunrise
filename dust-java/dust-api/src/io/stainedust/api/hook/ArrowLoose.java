package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ArrowLooseEvent`: an armed bow is released or a player fires a loaded crossbow. Cancel or set `charge` negative to prevent the shot; a crossbow starts at `1` and other non-negative values do not change its shot. A bow uses the edited held-tick charge. `has_ammo` is always true.
 */
public final class ArrowLoose {
    public static final String ID = "arrow_loose";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ArrowLooseEvent";

    private ArrowLoose() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
