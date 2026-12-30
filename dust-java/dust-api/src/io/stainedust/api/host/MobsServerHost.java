package io.stainedust.api.host;

/**
 * Sunrise host area interface: MobsServerHost (1 methods).
 */
public interface MobsServerHost {
    /** Side: server | Area: mobs | Rust: {@code fn dragon(&self, entity: EntityRef) -> Option<DragonRef>;} */
    Object dragon(Object... args);
}
