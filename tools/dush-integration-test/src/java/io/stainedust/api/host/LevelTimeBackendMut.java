package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTimeBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets the time of the level's own clock (its dimension type's `default_clock`, the one `level_clock_time` reads) to `time` ticks, as `/time set <time>` run in that level does: `time_skip`
 * Metodo: level_set_clock_time  |  assinatura: fn level_set_clock_time(&mut self, level: LevelRef, time: i64) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelTimeBackendMut extends Host {
    // level_set_clock_time fn level_set_clock_time(&mut self, level: LevelRef, time: i64) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}