package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LivingBackend do Sunrise (espelho DUSH).
 * Side: both. The entity's instance of `effect` (`LivingEntity.getEffect`): its id namespaced as the registry has it, the ticks left (-1 infinite), the amplifier and the flags. The effect is a registrat
 * Metodo: living_effect  |  assinatura: fn living_effect(&self, living: LivingRef, effect: EffectKey) -> Option<ActiveEffect>;
 */
@SideAnnotation(Side.BOTH)
public interface LivingBackend extends Host {
    // living_effect fn living_effect(&self, living: LivingRef, effect: EffectKey) -> Option<ActiveEffect>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}