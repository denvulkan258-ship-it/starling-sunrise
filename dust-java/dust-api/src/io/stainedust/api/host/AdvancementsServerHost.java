package io.stainedust.api.host;

/**
 * Sunrise host area interface: AdvancementsServerHost (1 methods).
 */
public interface AdvancementsServerHost {
    /** Side: server | Area: advancements | Rust: {@code fn advancement(&mut self, id: &Identifier) -> Option<AdvancementInfo>;} */
    Object advancement(Object... args);
}
