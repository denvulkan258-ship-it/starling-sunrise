package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The mouse sensitivity and cinematic camera option a grabbed player's mouse turn reads this frame (`MouseHandler.turnPlayer`). Change either for this turn only; the options are unchanged. Client-side. This shapes how far the mouse turns the view; `player_turn` adjusts the relative `Entity.turn` delta across all look devices (mouse, controller and keyboard), and `ClientHost::set_local_rotation` sets the view directly. All three meet in the same angles the tick's move packet sends.
 */
public final class CalculatePlayerTurn {
    public static final String ID = "calculate_player_turn";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private CalculatePlayerTurn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
