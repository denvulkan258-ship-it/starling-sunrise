package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelDragonFightBackend (1 methods).
 */
public interface LevelDragonFightBackend {
    /** Side: server | Area: level_dragon_fight | Rust: {@code fn level_dragon_fight(&self, level: LevelRef) -> Option<DragonFightState>;} */
    Object level_dragon_fight(Object... args);
}
