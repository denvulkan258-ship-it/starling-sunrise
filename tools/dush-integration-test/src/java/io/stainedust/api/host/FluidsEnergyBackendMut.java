package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host FluidsEnergyBackendMut do Sunrise (espelho DUSH).
 * Side: server. `SimpleEnergyHandler.insert`: puts up to `amount` into the buffer at `at` (`native_energy_amount`) through its side, no more than its room and its limit per call, kept by transaction `tx
 * Metodo: energy_insert  |  assinatura: fn energy_insert(&mut self, at: BlockSide, amount: u32, tx: &TransactionContext) -> u32;
 */
@SideAnnotation(Side.SERVER)
public interface FluidsEnergyBackendMut extends Host {
    // energy_insert fn energy_insert(&mut self, at: BlockSide, amount: u32, tx: &TransactionContext) -> u32;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}