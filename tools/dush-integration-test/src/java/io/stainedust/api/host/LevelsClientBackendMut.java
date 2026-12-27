package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelsClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Show or clear the crack of `breaker` on the block at `pos` in this client's own view (`LevelRenderer.destroyBlockProgress`): stages 0..9 show a crack, any other stage removes it. Nothing
 * Metodo: level_set_client_break_progress  |  assinatura: fn level_set_client_break_progress( &mut self, level: LevelRef, breaker: i32, pos: [i32; 3], progress: i32, ) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface LevelsClientBackendMut extends Host {
    // level_set_client_break_progress fn level_set_client_break_progress( &mut self, level: LevelRef, breaker: i32, pos: [i32; 3], progress: i32, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}