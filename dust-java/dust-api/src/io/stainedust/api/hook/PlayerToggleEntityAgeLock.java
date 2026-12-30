package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player toggled an ageable mob's age lock with a golden dandelion, after the lock and item use changed.
 */
public final class PlayerToggleEntityAgeLock {
    public static final String ID = "player_toggle_entity_age_lock";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerToggleEntityAgeLockEvent";

    private PlayerToggleEntityAgeLock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
