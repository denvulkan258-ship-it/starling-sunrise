package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelLightBackend do Sunrise (espelho DUSH).
 * Side: both. `Level.getSkyDarken`: the sky-light reduction from dimension, time and weather. Reads any loaded server level, including parked levels, or the current client level. None for a stale or una
 * Metodo: level_get_sky_darken  |  assinatura: fn level_get_sky_darken(&self, level: LevelRef) -> Option<i32>;
 */
@SideAnnotation(Side.BOTH)
public interface LevelLightBackend extends Host {
    // level_get_sky_darken fn level_get_sky_darken(&self, level: LevelRef) -> Option<i32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}