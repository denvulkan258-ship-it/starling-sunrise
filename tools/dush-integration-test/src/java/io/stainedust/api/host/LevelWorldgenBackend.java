package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelWorldgenBackend do Sunrise (espelho DUSH).
 * Side: server. `ServerLevel.findClosestBiome3d`: search this level's generator for an id or `#tag`. The result follows vanilla's sampled spiral and vertical order; it is not a search through edited bio
 * Metodo: level_find_closest_biome  |  assinatura: fn level_find_closest_biome( &self, level: LevelRef, biome: &str, parameters: BiomeSearch, ) -> Option<BiomeSearchResult>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelWorldgenBackend extends Host {
    // level_find_closest_biome fn level_find_closest_biome( &self, level: LevelRef, biome: &str, parameters: BiomeSearch, ) -> Option<BiomeSearchResult>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}