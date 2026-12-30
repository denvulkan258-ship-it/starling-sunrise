package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelRulesBackendMut (1 methods).
 */
public interface LevelRulesBackendMut {
    /** Side: server | Area: level_rules | Rust: {@code fn level_set_game_rule(&mut self, level: LevelRef, rule: &str, value: GameRuleValue) -> bool;} */
    Object level_set_game_rule(Object... args);
}
