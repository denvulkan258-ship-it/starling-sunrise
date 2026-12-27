package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelEffectsClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Queues the ordinary hit crumb on `face` for the supplied state at `pos` (`ClientLevel.addBreakingParticles`). Uses the level random and the state's outline. Does not play a sound or redi
 * Metodo: level_add_breaking_particles  |  assinatura: fn level_add_breaking_particles( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, face: Direction, ) -> Result<bool, LevelWriteError>;
 */
@SideAnnotation(Side.CLIENT)
public interface LevelEffectsClientBackendMut extends Host {
    // level_add_breaking_particles fn level_add_breaking_particles( &mut self, level: LevelRef, pos: [i32; 3], state: BlockState, face: Direction, ) -> Result<bool, LevelWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}