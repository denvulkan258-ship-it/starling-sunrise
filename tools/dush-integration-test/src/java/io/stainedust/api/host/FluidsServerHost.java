package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host FluidsServerHost do Sunrise (espelho DUSH).
 * Side: server. What a liquid cell of `source` becomes beside one cell (`neighbour`, a block state whose fluid is read through it, so a waterlogged block holds water) with `below` under it: the open wor
 * Metodo: fluid_interaction_result  |  assinatura: fn fluid_interaction_result( &self, source: FluidState, neighbour: BlockState, below: BlockState, ) -> Option<BlockState>;
 */
@SideAnnotation(Side.SERVER)
public interface FluidsServerHost extends Host {
    // fluid_interaction_result fn fluid_interaction_result( &self, source: FluidState, neighbour: BlockState, below: BlockState, ) -> Option<BlockState>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}