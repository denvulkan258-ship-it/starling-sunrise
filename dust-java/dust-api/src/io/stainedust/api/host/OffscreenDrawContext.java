package io.stainedust.api.host;

/**
 * Sunrise host area interface: OffscreenDrawContext (4 methods).
 */
public interface OffscreenDrawContext {
    /** Side: server | Area: draw | Rust: {@code fn draw_mesh( &mut self, pipeline: RenderPipelineRef, mesh: MeshRef, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<(), PipelineDrawError>;} */
    Object draw_mesh(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_vertices( &mut self, pipeline: RenderPipelineRef, vertices: &[&[u8]], indices: Option<(IndexFormat, &[u8])>, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<(), PipelineDrawError>;} */
    Object draw_vertices(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_indirect(&mut self, draw: &IndirectDraw<'_>) -> Result<(), PipelineDrawError>;} */
    Object draw_indirect(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn pipeline_quads( &mut self, pipeline: RenderPipelineRef, quads: &[PipelineQuad], ) -> Result<(), PipelineDrawError>;} */
    Object pipeline_quads(Object... args);
}
