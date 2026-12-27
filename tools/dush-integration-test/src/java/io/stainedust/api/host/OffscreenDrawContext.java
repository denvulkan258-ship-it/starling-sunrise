package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host OffscreenDrawContext do Sunrise (espelho DUSH).
 * Record a retained GPU [`MeshRef`] draw into this offscreen pass. Checked as [`WorldDrawContext::draw_mesh`] checks it: [`PipelineDrawError::InvalidRange`] for a range outside the mesh, and for a `Quad
 * Metodo: draw_mesh  |  assinatura: fn draw_mesh( &mut self, pipeline: RenderPipelineRef, mesh: MeshRef, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<(), PipelineDrawError>;
 */
@SideAnnotation(Side.SERVER)
public interface OffscreenDrawContext extends Host {
    // draw_mesh fn draw_mesh( &mut self, pipeline: RenderPipelineRef, mesh: MeshRef, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<(), PipelineDrawError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}