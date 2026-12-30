package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BonemealEvent`: bone meal from `stack` used on the block `state` at `pos` (`BoneMealItem.growCrop`), by `player` or, when it is `None`, by a dispenser or a villager. `valid_bonemeal_target` is the block's `isValidBonemealTarget`. Cancel skips vanilla's growth, the block's own bone meal Parts and the meal's use: `growCrop` then answers `successful` (`setSuccessful`), which is `false` unless a mod sets it. Fired on both sides; changes to `stack` stay. Set it to None to consume the whole stack. If a submitted stack is refused, the previous stack stays; that refusal does not change `successful` or cancellation.
 */
public final class Bonemeal {
    public static final String ID = "bonemeal";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BonemealEvent";

    private Bonemeal() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
