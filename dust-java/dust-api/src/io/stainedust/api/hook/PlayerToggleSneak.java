package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A guest's client changed sneaking in its player input packet, after the hub applied the new state. The guest's state is swapped in. Server-side.
 */
public final class PlayerToggleSneak {
    public static final String ID = "player_toggle_sneak";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerToggleSneakEvent";

    private PlayerToggleSneak() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
