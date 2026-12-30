package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A sculk sensor or shrieker received a vibration for `event` at `pos`. Set `cancel` to suppress its response. Server-side.
 */
public final class BlockReceiveGame {
    public static final String ID = "block_receive_game";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlockReceiveGameEvent";

    private BlockReceiveGame() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
