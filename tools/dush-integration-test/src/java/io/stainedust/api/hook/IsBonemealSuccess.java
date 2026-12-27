package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BonemealableBlock.isBonemealSuccess` for a block that answered `is_valid_bonemeal_target`, after it did: set `success` to grow it this time. Vanilla draws the level's random here (`isBonemealSuccess(Level, RandomSource, BlockPos, BlockState)`). Use `host.with_random(|rng| rng.next_int_bound(bound))` to draw from that live stream in vanilla's order. Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface IsBonemealSuccess {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void isBonemealSuccess(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Boolean success, CallbackInfo ci);
}