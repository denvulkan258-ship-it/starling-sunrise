package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelWeatherBackend do Sunrise (espelho DUSH).
 * Side: both. The rain and thunder levels, each 0.0 to 1.0 (`Level.getRainLevel`, `getThunderLevel` at partial tick 1.0, with thunder scaled by rain): both 0 in a level with no weather. Strengths are lo
 * Metodo: level_weather  |  assinatura: fn level_weather(&self, level: LevelRef) -> Option<(f32, f32)>;
 */
@SideAnnotation(Side.BOTH)
public interface LevelWeatherBackend extends Host {
    // level_weather fn level_weather(&self, level: LevelRef) -> Option<(f32, f32)>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}