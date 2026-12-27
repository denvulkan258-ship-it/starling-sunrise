package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RenderAssets do Sunrise (espelho DUSH).
 * Side: client. Published asset/data read: available in Setup, Reloading and World. Resolve a registered standalone model once in `client_setup` and again in `client_resources_reloaded`, not each frame.
 * Metodo: model  |  assinatura: fn model(&self, id: &Identifier) -> Result<ModelRef, ModelError>;
 */
@SideAnnotation(Side.CLIENT)
public interface RenderAssets extends Host {
    // model fn model(&self, id: &Identifier) -> Result<ModelRef, ModelError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}