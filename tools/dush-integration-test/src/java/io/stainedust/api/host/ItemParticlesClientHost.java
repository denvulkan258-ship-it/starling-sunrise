package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemParticlesClientHost do Sunrise (espelho DUSH).
 * Resolve vanilla's `ItemParticleOption` for this stack using the ground display context and seed 0, exactly like the game's eating particles. Includes every resolved model layer's particle sprite, resp
 * Metodo: item_particle_options  |  assinatura: fn item_particle_options(&self, stack: &ItemStack) -> Option<ParticleOptions>;
 */
@SideAnnotation(Side.SERVER)
public interface ItemParticlesClientHost extends Host {
    // item_particle_options fn item_particle_options(&self, stack: &ItemStack) -> Option<ParticleOptions>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}