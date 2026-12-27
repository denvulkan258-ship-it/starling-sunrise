package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host WorldOitPassDrawContext do Sunrise (espelho DUSH).
 * Which OIT sub-pass is currently active (`DepthBounds`, `Transmittance`, or `Accumulate`).
 * Metodo: oit_stage  |  assinatura: fn oit_stage(&self) -> OitStage;
 */
@SideAnnotation(Side.SERVER)
public interface WorldOitPassDrawContext extends Host {
    // oit_stage fn oit_stage(&self) -> OitStage;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}