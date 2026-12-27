package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelEffectsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Plays sound event `sound` at `at` for the players in this level within range (16 blocks, times the volume above 1), as `ServerLevel.playSound(except, ...)` does, under `source`'s volume 
 * Metodo: level_play_sound  |  assinatura: fn level_play_sound( &mut self, level: LevelRef, sound: &str, at: [f64; 3], source: SoundSource, volume: f32, pitch: f32, except: Option<PlayerRef>, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelEffectsBackendMut extends Host {
    // level_play_sound fn level_play_sound( &mut self, level: LevelRef, sound: &str, at: [f64; 3], source: SoundSource, volume: f32, pitch: f32, except: Option<PlayerRef>, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}