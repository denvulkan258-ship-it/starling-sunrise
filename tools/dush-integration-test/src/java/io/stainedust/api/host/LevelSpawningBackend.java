package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelSpawningBackend do Sunrise (espelho DUSH).
 * Side: server. The level's natural spawning limits by category ([`SpawnLimits`]): [`SpawnLimits::VANILLA`] until a mod sets others. Reads parked levels. None on a client and for a stale handle.
 * Metodo: level_spawn_limits  |  assinatura: fn level_spawn_limits(&self, level: LevelRef) -> Option<SpawnLimits>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelSpawningBackend extends Host {
    // level_spawn_limits fn level_spawn_limits(&self, level: LevelRef) -> Option<SpawnLimits>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}