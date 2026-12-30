package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `VegetationBlock.mayPlaceOn` for the plant `state` on `ground` at `ground_pos`. The plant inherits vegetation rules from its template or opts into them in its block declaration. Only when the soil's `can_sustain_plant` leaves the decision to the plant does this method answer what it can stand on. Answer only for your own blocks. The level is read-only. Asked on both sides, as vanilla asks it: a client asks it from its placement prediction and its own shape updates, with its loaded copy of the level (match `LevelSide`). Reads a client can't answer, tag tests among them, are `None` there, and `BlockEntityPartState::state_in` gives its default: never answer from those as if they were the server's. Answer `None` on a client where only a server can decide: the plant's default rule then predicts, and the server still decides. Version 2 is catalog metadata; rebuild for the `LevelSide` signature. A disabled owner's subscribed rule preserves a plant of this type already at the position or settling there, but does not authorize a new planting.
 */
public final class MayPlaceOn {
    public static final String ID = "may_place_on";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private MayPlaceOn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
