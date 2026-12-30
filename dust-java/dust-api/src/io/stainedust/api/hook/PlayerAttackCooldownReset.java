package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player reset their attack strength by swinging (`handlePunch`). The swing and reset have already happened. The player's state is not swapped in. Server-side.
 */
public final class PlayerAttackCooldownReset {
    public static final String ID = "player_attack_cooldown_reset";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerAttackCooldownResetEvent";

    private PlayerAttackCooldownReset() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
