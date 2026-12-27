package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTickingBackendMut do Sunrise (espelho DUSH).
 * Side: server. Run the block at `pos`'s scheduled tick now (`ServerLevel.tickBlock`): the path a due tick from the queue takes, the block's part first, else `BlockState.tick`, with the same random draw
 * Metodo: level_block_tick  |  assinatura: fn level_block_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelTickingBackendMut extends Host {
    // level_block_tick fn level_block_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}