package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player's destroy speed for the block at `pos` may be changed or canceled. A client without this mod predicts vanilla destroy speed; the server remains authoritative and corrects the resulting block-breaking progress.
 */
public final class PlayerBreakSpeed {
    public static final String ID = "player_break_speed";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerBreakSpeed() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
