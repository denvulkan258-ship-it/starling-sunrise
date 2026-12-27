package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BlockStatesBackend do Sunrise (espelho DUSH).
 * Side: both. The age read by `BlockStates::weathering_age`.
 * Metodo: block_weathering_age  |  assinatura: fn block_weathering_age(&self, state: BlockState) -> Option<WeatheringAge>;
 */
@SideAnnotation(Side.BOTH)
public interface BlockStatesBackend extends Host {
    // block_weathering_age fn block_weathering_age(&self, state: BlockState) -> Option<WeatheringAge>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}