package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `MobEffect.onEffectAdded`: called on the [`MobEffectPart`]s attached to the mod effect `effect` after `LivingEntity.addEffect` inserts an instance of `effect` onto `entity` that the entity did not already have (after attribute modifiers and the vanilla added sound, before `onEffectStarted`). Does not fire on reapplications, `forceAddEffect`, world load or client sync. The declaring package's parts run first, then dependent packages in dispatch and registration order. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface OnEffectAdded {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onEffectAdded(java.lang.Object effect, java.lang.Object entity, java.lang.Integer amplifier, CallbackInfo ci);
}