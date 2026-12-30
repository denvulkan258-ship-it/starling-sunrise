package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BonemealableBlock.isBonemealSuccess` for a block that answered `is_valid_bonemeal_target`, after it did: set `success` to grow it this time. Vanilla draws the level's random here (`isBonemealSuccess(Level, RandomSource, BlockPos, BlockState)`). Use `host.with_random(|rng| rng.next_int_bound(bound))` to draw from that live stream in vanilla's order. Authoritative servers only.
 */
public final class IsBonemealSuccess {
    public static final String ID = "is_bonemeal_success";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private IsBonemealSuccess() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
