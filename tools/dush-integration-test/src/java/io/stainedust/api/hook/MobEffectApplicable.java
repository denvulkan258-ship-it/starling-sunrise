package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `MobEffectEvent.Applicable`, vanilla's `LivingEntity.canBeAffected`: asked wherever the game checks whether the resolved `EffectKey` `effect` (`minecraft:poison`) can land on the living entity `entity` (a [`LivingRef`], the player's own included), before `addEffect` accepts it. Unlike the effect hooks above this fires for every effect, vanilla's included, and only when an add is in flight. The first mod to answer decides: `Allow` or `Deny` overrides the vanilla tag check; an unanswered hook falls back to it. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MobEffectApplicable {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void mobEffectApplicable(java.lang.Object entity, java.lang.Object effect, java.util.Optional<java.lang.Object> applicable, CallbackInfo ci);
}