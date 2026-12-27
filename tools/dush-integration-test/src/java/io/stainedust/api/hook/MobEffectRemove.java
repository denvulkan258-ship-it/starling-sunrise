package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `MobEffectEvent.Remove`, vanilla `LivingEntity.removeEffect`: the resolved `EffectKey` `effect` (`minecraft:speed`, amplifier `amplifier`) on the living entity `entity` (a [`LivingRef`], the player's own included) is about to be removed by any path that walks the vanilla funnel: a command or milk for the player, a cure for a zombie villager, a mod's removal helper. Cancel and the effect stays. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MobEffectRemove {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void mobEffectRemove(java.lang.Object entity, java.lang.Object effect, java.lang.Integer amplifier, java.lang.Boolean cancel, CallbackInfo ci);
}