package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelRulesBackend do Sunrise (espelho DUSH).
 * Side: server. The difficulty (`Level.getDifficulty`): `peaceful`, `easy`, `normal` or `hard`, as `/difficulty` names it.
 * Metodo: level_difficulty  |  assinatura: fn level_difficulty(&self, level: LevelRef) -> Option<&'static str>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelRulesBackend extends Host {
    // level_difficulty fn level_difficulty(&self, level: LevelRef) -> Option<&'static str>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}