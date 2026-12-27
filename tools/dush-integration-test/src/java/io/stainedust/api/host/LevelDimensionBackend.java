package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelDimensionBackend do Sunrise (espelho DUSH).
 * Side: both. The dimension's logical height (`ServerLevel.getLogicalHeight`), which may differ from build height. Reads active and parked server levels or the client's current level. None for a stale o
 * Metodo: level_logical_height  |  assinatura: fn level_logical_height(&self, level: LevelRef) -> Option<i32>;
 */
@SideAnnotation(Side.BOTH)
public interface LevelDimensionBackend extends Host {
    // level_logical_height fn level_logical_height(&self, level: LevelRef) -> Option<i32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}