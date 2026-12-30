package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player empties a bucket at `pos` (`fluid`: `minecraft:water`, `minecraft:lava`, `minecraft:powder_snow`; a fish or axolotl bucket empties `minecraft:water`): where `BucketItem.use` has found the block the fluid goes into and the player may build there, right before it is placed. Set `cancel` and nothing is poured and the bucket stays full. The player's state is swapped in, so `PlayerRef::tell` answers them. Only for guests of a server. Not heard: a dispenser, a cauldron, and a fluid a block places itself.
 */
public final class BucketEmpty {
    public static final String ID = "bucket_empty";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BucketEmptyEvent";

    private BucketEmpty() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
