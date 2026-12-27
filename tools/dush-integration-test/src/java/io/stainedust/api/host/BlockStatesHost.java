package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BlockStatesHost do Sunrise (espelho DUSH).
 * Side: both. Resolve a registered fluid identifier.
 * Metodo: fluid_key  |  assinatura: fn fluid_key(&self, id: &str) -> Option<FluidKey>;
 */
@SideAnnotation(Side.BOTH)
public interface BlockStatesHost extends Host {
    // fluid_key fn fluid_key(&self, id: &str) -> Option<FluidKey>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}