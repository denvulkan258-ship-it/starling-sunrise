package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelsHost do Sunrise (espelho DUSH).
 * Side: both. Whether a mod with the `sunrise-mod.toml` id `id` is installed: a native or content-only package (Fabric's `FabricLoader.isModLoaded`, NeoForge's `ModList.isLoaded`). The list is fixed at 
 * Metodo: is_loaded  |  assinatura: fn is_loaded(&self, id: &str) -> bool;
 */
@SideAnnotation(Side.BOTH)
public interface LevelsHost extends Host {
    // is_loaded fn is_loaded(&self, id: &str) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}