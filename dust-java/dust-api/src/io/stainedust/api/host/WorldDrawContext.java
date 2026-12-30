package io.stainedust.api.host;

/**
 * Sunrise host area interface: WorldDrawContext (15 methods).
 */
public interface WorldDrawContext {
    /** Side: server | Area: draw | Rust: {@code fn draw_instance_group(&mut self, group: InstanceGroupRef) -> Result<(), GroupError>;} */
    Object draw_instance_group(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn lines(&mut self, lines: &[WorldLine]) -> Result<(), DrawError>;} */
    Object lines(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn quads(&mut self, quads: &[WorldQuad]) -> Result<(), DrawError>;} */
    Object quads(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn pipeline_quads( &mut self, pipeline: RenderPipelineRef, quads: &[PipelineQuad], ) -> Result<(), PipelineDrawError>;} */
    Object pipeline_quads(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_mesh( &mut self, pipeline: RenderPipelineRef, mesh: MeshRef, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<(), PipelineDrawError>;} */
    Object draw_mesh(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_vertices( &mut self, pipeline: RenderPipelineRef, vertices: &[&[u8]], indices: Option<(IndexFormat, &[u8])>, draw: MeshDraw, bindings: &DrawBindings<'_>, ) -> Result<(), PipelineDrawError>;} */
    Object draw_vertices(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_indirect(&mut self, draw: &IndirectDraw<'_>) -> Result<(), PipelineDrawError>;} */
    Object draw_indirect(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn name_tag( &mut self, at: [f64; 3], text: &Text, options: NameTagOptions, ) -> Result<(), DrawError>;} */
    Object name_tag(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text( &mut self, origin: [f64; 3], pose: [f32; 12], text: &Text, options: WorldTextOptions, ) -> Result<f32, DrawError>;} */
    Object text(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text_width(&self, text: &Text) -> f32;} */
    Object text_width(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_text_mesh( &mut self, mesh: TextMeshRef, origin: [f64; 3], pose: [f32; 12], argb: u32, ) -> Result<f32, DrawError>;} */
    Object draw_text_mesh(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_model_instances( &mut self, model: ModelRef, instances: &[ModelInstance], ) -> Result<(), InstanceError>;} */
    Object draw_model_instances(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn with_pipeline_modifier( &mut self, modifier: PipelineModifierRef, draw: &mut dyn FnMut(&mut dyn WorldDrawContext), );} */
    Object with_pipeline_modifier(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn set_pack_uniform(&mut self, name: &str, value: PackUniformValue) -> bool;} */
    Object set_pack_uniform(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn pack_override_state( &self, pipeline: RenderPipelineRef, ) -> Result<PackOverrideState, RenderPipelineError>;} */
    Object pack_override_state(Object... args);
}
