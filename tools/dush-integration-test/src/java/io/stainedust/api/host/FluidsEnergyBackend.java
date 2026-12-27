package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host FluidsEnergyBackend do Sunrise (espelho DUSH).
 * Side: server. The energy the buffer of the mod block at `at` in the level in place holds, for the game's own energy capability: none where no buffer is, in another level, a chunk that isn't loaded, or
 * Metodo: energy_amount  |  assinatura: fn energy_amount(&self, at: BlockSide) -> Option<u32>;
 */
@SideAnnotation(Side.SERVER)
public interface FluidsEnergyBackend extends Host {
    // energy_amount fn energy_amount(&self, at: BlockSide) -> Option<u32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}