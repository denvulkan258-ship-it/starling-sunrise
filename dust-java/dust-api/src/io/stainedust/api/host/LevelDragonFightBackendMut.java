package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelDragonFightBackendMut (2 methods).
 */
public interface LevelDragonFightBackendMut {
    /** Side: server | Area: level_dragon_fight | Rust: {@code fn level_dragon_fight_try_respawn(&mut self, level: LevelRef) -> bool;} */
    Object level_dragon_fight_try_respawn(Object... args);

    /** Side: server | Area: level_dragon_fight | Rust: {@code fn level_dragon_fight_reset_spike_crystals(&mut self, level: LevelRef) -> bool;} */
    Object level_dragon_fight_reset_spike_crystals(Object... args);
}
