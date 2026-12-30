package io.stainedust.api.host;

/**
 * Sunrise host area interface: RaidsBackendMut (2 methods).
 */
public interface RaidsBackendMut {
    /** Side: server | Area: raids | Rust: {@code fn raid_set_omen_level(&mut self, raid: RaidRef, level: i32) -> bool;} */
    Object raid_set_omen_level(Object... args);

    /** Side: server | Area: raids | Rust: {@code fn raid_stop(&mut self, raid: RaidRef) -> bool;} */
    Object raid_stop(Object... args);
}
