package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTimeBackend do Sunrise (espelho DUSH).
 * Side: client. The displayed level's configured ticks per second (`ClientLevel.tickRateManager().tickrate()`), unchanged by freezing or slow frames. None for any other level, a stale handle, outside a 
 * Metodo: level_tick_rate  |  assinatura: fn level_tick_rate(&self, level: LevelRef) -> Result<Option<f32>, LevelReadError>;
 */
@SideAnnotation(Side.CLIENT)
public interface LevelTimeBackend extends Host {
    // level_tick_rate fn level_tick_rate(&self, level: LevelRef) -> Result<Option<f32>, LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}