package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host FrameGraphContext do Sunrise (espelho DUSH).
 * Allocate a transient per-frame offscreen render target (`FrameGraphBuilder.createInternal`). Pooled across frames and released after the last pass in the compiled graph that reads it. Passes that writ
 * Metodo: create_transient  |  assinatura: fn create_transient( &mut self, desc: &RenderTargetDescriptor, ) -> Result<TransientTargetId, RenderTargetError>;
 */
@SideAnnotation(Side.SERVER)
public interface FrameGraphContext extends Host {
    // create_transient fn create_transient( &mut self, desc: &RenderTargetDescriptor, ) -> Result<TransientTargetId, RenderTargetError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}