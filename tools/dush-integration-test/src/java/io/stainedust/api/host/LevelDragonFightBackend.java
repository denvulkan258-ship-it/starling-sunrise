package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelDragonFightBackend do Sunrise (espelho DUSH).
 * Side: server. The level's dragon fight (`EnderDragonFight`): whether it is won, whether a dragon of it was killed before, the respawn stage and the crystals on the pillars, whether or not its dragon l
 * Metodo: level_dragon_fight  |  assinatura: fn level_dragon_fight(&self, level: LevelRef) -> Option<DragonFightState>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelDragonFightBackend extends Host {
    // level_dragon_fight fn level_dragon_fight(&self, level: LevelRef) -> Option<DragonFightState>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}