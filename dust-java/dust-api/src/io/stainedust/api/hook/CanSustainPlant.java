package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IBlockExtension.canSustainPlant` for the soil `ground` at `ground_pos` and the plant `state` above it, asked before the plant answers its own `mayPlaceOn` (`may_place_on`) wherever vanilla's plant rule reads its ground: when the plant is placed, from its shape update and wherever else vanilla asks. `Some(true)` lets the plant stand there, `Some(false)` refuses it (a planted one pops off when its ground changes to this block), and left `None` the plant's own `may_place_on` answers, as vanilla's does. Answer only for your own soil. The level is read-only. Runs on every shape update of a plant over a part's block: keep it short. Asked on both sides, as vanilla asks it: a client asks it from its placement prediction and its own shape updates, with its loaded copy of the level (match `LevelSide`). Reads a client can't answer, tag tests among them, are `None` there, and `BlockEntityPartState::state_in` gives its default: never answer from those as if they were the server's. Answer `None` on a client where only a server can decide: the template's rule then predicts, and the server still decides. Version 2 is catalog metadata; rebuild for the `LevelSide` signature. A disabled owner's subscribed soil rule supports plants of this type already above it or settling there, but does not authorize a new planting.
 */
public final class CanSustainPlant {
    public static final String ID = "can_sustain_plant";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private CanSustainPlant() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
