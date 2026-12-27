package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host WorldEditBackendMut do Sunrise (espelho DUSH).
 * Side: server. Applies the runs of `edit` at once straight into the chunks of this server level (active or parked), with what `fill ... strict` does for block entities (a block replaced by another lose
 * Metodo: level_edit_blocks  |  assinatura: fn level_edit_blocks( &mut self, level: LevelRef, edit: &BlockEdit, ) -> Result<u64, BlockEditError>;
 */
@SideAnnotation(Side.SERVER)
public interface WorldEditBackendMut extends Host {
    // level_edit_blocks fn level_edit_blocks( &mut self, level: LevelRef, edit: &BlockEdit, ) -> Result<u64, BlockEditError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}