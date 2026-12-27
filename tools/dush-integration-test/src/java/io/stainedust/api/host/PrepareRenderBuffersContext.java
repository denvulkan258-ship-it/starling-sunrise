package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PrepareRenderBuffersContext do Sunrise (espelho DUSH).
 * Prepare an atomic batch of unlit ARGB world lines for `stage`.
 * Metodo: lines  |  assinatura: fn lines( &mut self, stage: RenderLevelStage, lines: &[WorldLine], ) -> Result<PreparedWorldDraw, DrawError>;
 */
@SideAnnotation(Side.SERVER)
public interface PrepareRenderBuffersContext extends Host {
    // lines fn lines( &mut self, stage: RenderLevelStage, lines: &[WorldLine], ) -> Result<PreparedWorldDraw, DrawError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}