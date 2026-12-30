package io.stainedust.api.host;

/**
 * Sunrise host area interface: LivingClientBackend (1 methods).
 */
public interface LivingClientBackend {
    /** Side: client | Area: living | Rust: {@code fn living_effect_blend_factor( &self, living: LivingRef, effect: EffectKey, partial: f32, ) -> Option<f32>;} */
    Object living_effect_blend_factor(Object... args);
}
