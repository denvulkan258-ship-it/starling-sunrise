package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LivingBackendMut do Sunrise (espelho DUSH).
 * Side: server. Pushes the living entity away from `direction` ([x, z]) using `LivingEntity.knockback`. `living_knockback` can edit or cancel the push before knockback resistance is applied. A successfu
 * Metodo: living_knockback  |  assinatura: fn living_knockback(&mut self, living: LivingRef, strength: f64, direction: [f64; 2]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LivingBackendMut extends Host {
    // living_knockback fn living_knockback(&mut self, living: LivingRef, strength: f64, direction: [f64; 2]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}