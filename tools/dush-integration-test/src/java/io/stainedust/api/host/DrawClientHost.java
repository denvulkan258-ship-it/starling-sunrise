package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DrawClientHost do Sunrise (espelho DUSH).
 * Side: client. Fluid `fluid`'s name as the lang names it (`fluid_type.<mod>.<name>`, vanilla's by its block), else its path in words.
 * Metodo: fluid_name  |  assinatura: fn fluid_name(&self, fluid: &str) -> String;
 */
@SideAnnotation(Side.CLIENT)
public interface DrawClientHost extends Host {
    // fluid_name fn fluid_name(&self, fluid: &str) -> String;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}