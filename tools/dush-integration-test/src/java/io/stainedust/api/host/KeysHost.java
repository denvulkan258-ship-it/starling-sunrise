package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host KeysHost do Sunrise (espelho DUSH).
 * Side: both. Resolve a biome by canonical namespaced id (`minecraft:plains`) in the installed world-data generation (server) or synced biome registry (client) as a scoped [`BiomeView`]. Returns [`Biome
 * Metodo: biome  |  assinatura: fn biome(&self, id: &str) -> Result<BiomeView<'_>, BiomeKeyError>;
 */
@SideAnnotation(Side.BOTH)
public interface KeysHost extends Host {
    // biome fn biome(&self, id: &str) -> Result<BiomeView<'_>, BiomeKeyError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}