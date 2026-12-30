package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's XP orb pickup cooldown changed to `ticks`. It is reported after the value changes. Server-side.
 */
public final class PlayerExpCooldownChange {
    public static final String ID = "player_exp_cooldown_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerExpCooldownChangeEvent";

    private PlayerExpCooldownChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
