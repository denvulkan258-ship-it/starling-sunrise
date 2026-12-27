package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LivingClientBackend do Sunrise (espelho DUSH).
 * Side: client. `LivingEntity.getEffectBlendFactor(effect, partialTick)` on a client: how far the effect has faded in, from 0 to 1, between the last tick and the next at `partial`. Darkness fades in and
 * Metodo: living_effect_blend_factor  |  assinatura: fn living_effect_blend_factor( &self, living: LivingRef, effect: EffectKey, partial: f32, ) -> Option<f32>;
 */
@SideAnnotation(Side.CLIENT)
public interface LivingClientBackend extends Host {
    // living_effect_blend_factor fn living_effect_blend_factor( &self, living: LivingRef, effect: EffectKey, partial: f32, ) -> Option<f32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}