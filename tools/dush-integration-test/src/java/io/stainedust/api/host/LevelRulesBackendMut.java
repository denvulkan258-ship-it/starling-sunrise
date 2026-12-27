package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelRulesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets game rule `rule` (`minecraft:keep_inventory` or `keep_inventory`) to `value`, as `/gamerule <rule> <value>` does (`GameRules.set` and `MinecraftServer.onGameRuleChanged`): the world
 * Metodo: level_set_game_rule  |  assinatura: fn level_set_game_rule(&mut self, level: LevelRef, rule: &str, value: GameRuleValue) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelRulesBackendMut extends Host {
    // level_set_game_rule fn level_set_game_rule(&mut self, level: LevelRef, rule: &str, value: GameRuleValue) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}