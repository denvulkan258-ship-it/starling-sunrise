package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `MobEffectEvent.Expired`, vanilla `LivingEntity.tickEffects`: the resolved `EffectKey` `effect` (`minecraft:speed`, amplifier `amplifier`) on the living entity `entity` (a [`LivingRef`], the player's own included) counted down to nothing and is about to leave. Cancel and the effect stays, kept at no ticks and asked again next tick; unanswered, the expiry runs. Fires only on the tick an effect actually expires, never per tick. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface MobEffectExpired {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void mobEffectExpired(java.lang.Object entity, java.lang.Object effect, java.lang.Integer amplifier, java.lang.Boolean cancel, CallbackInfo ci);
}