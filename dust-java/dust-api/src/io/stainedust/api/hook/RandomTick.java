package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An authoritative server's `ServerLevel.tickChunk` is about to random-tick the block `state` at `pos` (`BlockState.randomTick`): only blocks that tick randomly, a mod's as its vanilla template block does. Bone meal's random ticks (`StemBlock.performBonemeal`) don't fire it. Change the block with `LevelWriteHost::set_block_property` and set `handled` to skip the block's own random tick (a mod crop growing its own way); a block changed without `handled` takes its own random tick as it is now, if it still ticks randomly. Lava's fluid random tick runs either way. Its disabled owner's subscribed Part keeps the block inert instead of running the template tick.
 */
public final class RandomTick {
    public static final String ID = "random_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private RandomTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
