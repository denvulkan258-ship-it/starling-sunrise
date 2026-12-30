package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelRulesBackend (8 methods).
 */
public interface LevelRulesBackend {
    /** Side: server | Area: level_rules | Rust: {@code fn level_difficulty(&self, level: LevelRef) -> Option<&'static str>;} */
    Object level_difficulty(Object... args);

    /** Side: both | Area: level_rules | Rust: {@code fn level_is_hardcore(&self, level: LevelRef) -> Option<bool>;} */
    Object level_is_hardcore(Object... args);

    /** Side: server | Area: level_rules | Rust: {@code fn level_local_difficulty(&self, level: LevelRef, pos: [i32; 3]) -> Option<Difficulty>;} */
    Object level_local_difficulty(Object... args);

    /** Side: server | Area: level_rules | Rust: {@code fn level_game_rule_bool(&self, level: LevelRef, key: BoolGameRuleKey) -> Option<bool>;} */
    Object level_game_rule_bool(Object... args);

    /** Side: server | Area: level_rules | Rust: {@code fn level_game_rule_int(&self, level: LevelRef, key: IntGameRuleKey) -> Option<i32>;} */
    Object level_game_rule_int(Object... args);

    /** Side: server | Area: level_rules | Rust: {@code fn level_game_rule( &self, level: LevelRef, rule: &str, ) -> Result<Option<GameRuleValue>, LevelReadError>;} */
    Object level_game_rule(Object... args);

    /** Side: server | Area: level_rules | Rust: {@code fn level_visit_game_rules( &self, level: LevelRef, visit: &mut dyn FnMut(&str, GameRuleValue) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_game_rules(Object... args);

    /** Side: server | Area: level_rules | Rust: {@code fn level_enabled_features(&self, level: LevelRef) -> Option<FeatureFlags>;} */
    Object level_enabled_features(Object... args);
}
