package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Relative turn delta about to be applied to the local player (`Entity.turn`), in `Entity.turn` units where `1.0` equals `0.15` degrees (`x` is yaw, `y` is pitch). Fires on the client for every relative look source that turns the player (mouse after `calculate_player_turn`, controller stick, arrow keys and control-socket `turn`), skipping direct `ClientHost::set_local_rotation`. Edit `x` and `y` to scale or adjust the turn; an axis whose `(delta as f32) * 0.15` is not finite logs a warning and keeps its original delta.
 */
public final class PlayerTurn {
    public static final String ID = "player_turn";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerTurn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
