package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host KeysBackend do Sunrise (espelho DUSH).
 * Side: both. Resolve a persistent [`BiomeKey`] in the installed world-data generation (server) or synced biome registry (client) as a scoped [`BiomeView`].
 * Metodo: biome_view  |  assinatura: fn biome_view(&self, key: &BiomeKey) -> Result<BiomeView<'_>, BiomeKeyError>;
 */
@SideAnnotation(Side.BOTH)
public interface KeysBackend extends Host {
    // biome_view fn biome_view(&self, key: &BiomeKey) -> Result<BiomeView<'_>, BiomeKeyError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}