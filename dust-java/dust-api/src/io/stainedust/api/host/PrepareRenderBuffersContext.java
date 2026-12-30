package io.stainedust.api.host;

/**
 * Sunrise host area interface: PrepareRenderBuffersContext (6 methods).
 */
public interface PrepareRenderBuffersContext {
    /** Side: server | Area: draw | Rust: {@code fn lines( &mut self, stage: RenderLevelStage, lines: &[WorldLine], ) -> Result<PreparedWorldDraw, DrawError>;} */
    Object lines(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn quads( &mut self, stage: RenderLevelStage, quads: &[WorldQuad], ) -> Result<PreparedWorldDraw, DrawError>;} */
    Object quads(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn pipeline_quads( &mut self, stage: RenderLevelStage, pipeline: RenderPipelineRef, quads: &[PipelineQuad], ) -> Result<PreparedWorldDraw, PipelineDrawError>;} */
    Object pipeline_quads(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_mesh( &mut self, stage: RenderLevelStage, pipeline: RenderPipelineRef, mesh: MeshRef, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<PreparedWorldDraw, PipelineDrawError>;} */
    Object draw_mesh(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_vertices( &mut self, stage: RenderLevelStage, pipeline: RenderPipelineRef, vertices: &[&[u8]], indices: Option<(IndexFormat, &[u8])>, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<PreparedWorldDraw, PipelineDrawError>;} */
    Object draw_vertices(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_indirect( &mut self, stage: RenderLevelStage, draw: &IndirectDraw<'_>, ) -> Result<PreparedWorldDraw, PipelineDrawError>;} */
    Object draw_indirect(Object... args);
}
