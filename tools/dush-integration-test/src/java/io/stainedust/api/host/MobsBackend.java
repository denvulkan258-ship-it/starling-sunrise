package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MobsBackend do Sunrise (espelho DUSH).
 * Side: server. `EnderDragonPhaseManager.getCurrentPhase`.
 * Metodo: dragon_phase  |  assinatura: fn dragon_phase(&self, dragon: DragonRef) -> Option<DragonPhase>;
 */
@SideAnnotation(Side.SERVER)
public interface MobsBackend extends Host {
    // dragon_phase fn dragon_phase(&self, dragon: DragonRef) -> Option<DragonPhase>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}