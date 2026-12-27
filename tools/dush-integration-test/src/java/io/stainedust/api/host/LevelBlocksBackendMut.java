package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelBlocksBackendMut do Sunrise (espelho DUSH).
 * Side: server. Set property `key` to `value` on the block at `pos` through `Level.setBlock`, using the supplied update flags. Preserves the block entity. Returns `Ok(false)` for a missing property or v
 * Metodo: level_set_block_property  |  assinatura: fn level_set_block_property( &mut self, level: LevelRef, pos: [i32; 3], key: &str, value: &str, flags: BlockUpdateFlags, ) -> Result<bool, LevelWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelBlocksBackendMut extends Host {
    // level_set_block_property fn level_set_block_property( &mut self, level: LevelRef, pos: [i32; 3], key: &str, value: &str, flags: BlockUpdateFlags, ) -> Result<bool, LevelWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}