package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelDimensionBackendMut do Sunrise (espelho DUSH).
 * Side: server. Registers `passage` in the level ([`Passage`], #3775) and numbers it. The engine tells it to every Sunrise client holding its chunk ([`Passage::chunk`]) at the end of the server's tick, 
 * Metodo: level_register_passage  |  assinatura: fn level_register_passage( &mut self, level: LevelRef, passage: Passage, ) -> Result<PassageId, PassageRegistrationError>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelDimensionBackendMut extends Host {
    // level_register_passage fn level_register_passage( &mut self, level: LevelRef, passage: Passage, ) -> Result<PassageId, PassageRegistrationError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}