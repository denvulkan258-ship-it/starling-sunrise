package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemParticlesClientHost (1 methods).
 */
public interface ItemParticlesClientHost {
    /** Side: server | Area: item_particles | Rust: {@code fn item_particle_options(&self, stack: &ItemStack) -> Option<ParticleOptions>;} */
    Object item_particle_options(Object... args);
}
