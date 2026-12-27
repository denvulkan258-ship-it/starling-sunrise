package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelDragonFightBackendMut do Sunrise (espelho DUSH).
 * Side: server. `EnderDragonFight.tryRespawn`, as placing an End crystal does: when the fight is won and no respawn is under way, and a crystal stands on each side of the exit portal, the portal turns b
 * Metodo: level_dragon_fight_try_respawn  |  assinatura: fn level_dragon_fight_try_respawn(&mut self, level: LevelRef) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelDragonFightBackendMut extends Host {
    // level_dragon_fight_try_respawn fn level_dragon_fight_try_respawn(&mut self, level: LevelRef) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}