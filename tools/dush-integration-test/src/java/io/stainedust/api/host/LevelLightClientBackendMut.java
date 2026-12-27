package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelLightClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. The client's implementation of [`LevelRef::check_light`].
 * Metodo: level_check_light  |  assinatura: fn level_check_light(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface LevelLightClientBackendMut extends Host {
    // level_check_light fn level_check_light(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}