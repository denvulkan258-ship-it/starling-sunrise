package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `native_item_after_vertical_collision` lends a dropped item's active stack after vertical collision response, before block effects, merging and pickup. The block is the one selected by the legacy on-position query. `client` identifies prediction. Set `discard` (trait `Flow::Cancel`) or set the stack to None to consume the item without loot or pickup. A movement skipped by the normal item tick sends no notification. Bundles need "hooks": @API:item_after_vertical_collision@.
 */
@SideAnnotation(Side.BOTH)
public interface ItemAfterVerticalCollision {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void itemAfterVerticalCollision(java.lang.String dimension, java.lang.Boolean client, java.lang.Integer entity, java.lang.Object state, java.lang.Object blockpos, java.lang.Object itempos, java.util.Optional<java.lang.Object> stack, java.lang.Boolean discard, CallbackInfo ci);
}