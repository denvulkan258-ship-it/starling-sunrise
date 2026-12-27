package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Set a persisted container limit in 1..=99 under the transaction.
 * Metodo: container_set_stack_limit  |  assinatura: fn container_set_stack_limit( &mut self, at: BlockSide, limit: u32, tx: &TransactionContext, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface ItemsBackendMut extends Host {
    // container_set_stack_limit fn container_set_stack_limit( &mut self, at: BlockSide, limit: u32, tx: &TransactionContext, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}