package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelSavedDataBackend do Sunrise (espelho DUSH).
 * Side: server. `Raids.get(id)`: the raid saved under `id` in the requested level, if `Raids` still holds it (a stopped raid goes at its next tick).
 * Metodo: level_raid  |  assinatura: fn level_raid(&self, level: LevelRef, id: i32) -> Option<RaidRef>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelSavedDataBackend extends Host {
    // level_raid fn level_raid(&self, level: LevelRef, id: i32) -> Option<RaidRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}