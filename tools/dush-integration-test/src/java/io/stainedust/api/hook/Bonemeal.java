package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BonemealEvent`: bone meal from `stack` used on the block `state` at `pos` (`BoneMealItem.growCrop`), by `player` or, when it is `None`, by a dispenser or a villager. `valid_bonemeal_target` is the block's `isValidBonemealTarget`. Cancel skips vanilla's growth, the block's own bone meal Parts and the meal's use: `growCrop` then answers `successful` (`setSuccessful`), which is `false` unless a mod sets it. Fired on both sides; changes to `stack` stay. Set it to None to consume the whole stack. If a submitted stack is refused, the previous stack stays; that refusal does not change `successful` or cancellation.
 */
@SideAnnotation(Side.BOTH)
public interface Bonemeal {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void bonemeal(java.lang.Object dimension, java.util.Optional<java.math.BigInteger> player, java.util.Optional<java.lang.Integer> playerentityid, java.lang.Object pos, java.lang.Object state, java.lang.Object source, java.util.Optional<java.lang.Object> stack, java.lang.Boolean validbonemealtarget, java.lang.Boolean successful, java.lang.Boolean canceled, CallbackInfo ci);
}