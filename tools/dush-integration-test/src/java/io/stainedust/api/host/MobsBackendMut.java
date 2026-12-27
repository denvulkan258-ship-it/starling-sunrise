package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MobsBackendMut do Sunrise (espelho DUSH).
 * Metodo: initialize_pending_child  |  assinatura: fn initialize_pending_child( &mut self, child: UnspawnedMob, action: u64, ) -> Result<UnspawnedMob, UnspawnedMobError>;
 */
@SideAnnotation(Side.SERVER)
public interface MobsBackendMut extends Host {
    // initialize_pending_child fn initialize_pending_child( &mut self, child: UnspawnedMob, action: u64, ) -> Result<UnspawnedMob, UnspawnedMobError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}