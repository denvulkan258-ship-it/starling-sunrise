package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelBlockUpdatesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Tells kept capabilities at `pos` that a provider's answer there changed with no change of block or block entity (NeoForge's `invalidateCapabilities`), such as a machine whose side config
 * Metodo: level_invalidate_capabilities  |  assinatura: fn level_invalidate_capabilities(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelBlockUpdatesBackendMut extends Host {
    // level_invalidate_capabilities fn level_invalidate_capabilities(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}