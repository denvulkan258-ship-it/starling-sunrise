package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelWeatherBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets the server-wide weather parameters (`MinecraftServer.setWeatherParameters`). `level` names the origin and may be any resident level, including a parked one. The clear timer takes `c
 * Metodo: level_set_weather  |  assinatura: fn level_set_weather( &mut self, level: LevelRef, clear_ticks: i32, weather_ticks: i32, raining: bool, thundering: bool, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelWeatherBackendMut extends Host {
    // level_set_weather fn level_set_weather( &mut self, level: LevelRef, clear_ticks: i32, weather_ticks: i32, raining: bool, thundering: bool, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}