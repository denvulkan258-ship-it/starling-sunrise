package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RenderLevelStageContext do Sunrise (espelho DUSH).
 * The active pass capability for this stage, or [`StagePass::None`] for no-pass stages.
 * Metodo: pass  |  assinatura: fn pass(&mut self) -> StagePass<'_>;
 */
@SideAnnotation(Side.SERVER)
public interface RenderLevelStageContext extends Host {
    // pass fn pass(&mut self) -> StagePass<'_>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}