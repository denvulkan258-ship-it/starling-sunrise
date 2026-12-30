package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's experience level actually changed. A signed point grant reports once after it finishes, not once per level; level grants/debits and `ServerPlayer.setExperienceLevels` report their applied changes too. A canceled grant or a write of the same value is not reported.
 */
public final class PlayerLevelChange {
    public static final String ID = "player_level_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerLevelChangeEvent";

    private PlayerLevelChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
