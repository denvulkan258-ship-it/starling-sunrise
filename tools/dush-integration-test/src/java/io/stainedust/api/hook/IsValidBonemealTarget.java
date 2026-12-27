package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A block nothing in Sunrise knows a `BonemealableBlock` for is about to take bone meal: vanilla's `BonemealableBlock.isValidBonemealTarget`, `state` the block's own state at `pos`. Answer `valid` for your own blocks: the meal is used up on one as vanilla uses it up (the growth particles and the sound follow, whether or not the roll below grows it), from a player's `BoneMealItem.useOn`, from a dispenser and, on a crop (a villager bonemeals only a `CropBlock`), from a villager. Asked on both sides, as vanilla asks it on both, so a client predicts the use with your answer: say no where you can only grow on a server (match `LevelSide`). `Some(false)` refuses the meal, even on a block whose template takes it (vanilla's `growCrop` then keeps the meal); left `None`, the block keeps the `BonemealableBlock` its template gives it, or takes no bone meal. A disabled owner's subscribed Part refuses bone meal.
 */
@SideAnnotation(Side.BOTH)
public interface IsValidBonemealTarget {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void isValidBonemealTarget(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Boolean> valid, CallbackInfo ci);
}