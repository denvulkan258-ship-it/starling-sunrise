package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `LivingEntityUseItemEvent.Stop`: `entity` lets go of `stack` in `hand` before its use ran its time (`LivingEntity.releaseUsingItem`: the use button let go, a screen opened), `duration` the ticks left. Set `canceled` to skip the item's release (a bow doesn't shoot, a spyglass makes no sound, `release_using` isn't called); the use stops anyway. Not when the hand changed item, which stops the use without a release. Both sides, as `living_entity_use_item_tick`.
 */
@SideAnnotation(Side.BOTH)
public interface LivingEntityUseItemStop {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingEntityUseItemStop(java.lang.Object stack, java.util.Optional<java.lang.Integer> entity, java.lang.Object hand, java.lang.Integer duration, java.lang.Boolean canceled, CallbackInfo ci);
}