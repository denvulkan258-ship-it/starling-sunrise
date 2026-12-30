package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player changed a beacon's selected effects, after they were stored. Each selected effect is an `Option<EffectKey>`; None means no effect. Server-side.
 */
public final class PlayerChangeBeaconEffect {
    public static final String ID = "player_change_beacon_effect";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerChangeBeaconEffectEvent";

    private PlayerChangeBeaconEffect() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
