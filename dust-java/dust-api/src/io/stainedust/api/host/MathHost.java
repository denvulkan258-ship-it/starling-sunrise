package io.stainedust.api.host;

/**
 * Sunrise host area interface: MathHost (1 methods).
 */
public interface MathHost {
    /** Side: both | Area: math | Rust: {@code fn math_profile(&self) -> MathProfile;} */
    Object math_profile(Object... args);
}
