package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelSavedDataBackendMut do Sunrise (espelho DUSH).
 * Side: server. `LevelData.setRespawnData(RespawnData.of(level, ..))`, as `/setworldspawn` run in this level does: the world spawn moves to `pos` in this handle's level, facing `yaw` (wrapped to -180..1
 * Metodo: level_set_respawn_data  |  assinatura: fn level_set_respawn_data( &mut self, level: LevelRef, pos: [i32; 3], yaw: f32, pitch: f32, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelSavedDataBackendMut extends Host {
    // level_set_respawn_data fn level_set_respawn_data( &mut self, level: LevelRef, pos: [i32; 3], yaw: f32, pitch: f32, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}