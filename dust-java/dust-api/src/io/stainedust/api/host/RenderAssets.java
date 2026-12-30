package io.stainedust.api.host;

/**
 * Sunrise host area interface: RenderAssets (15 methods).
 */
public interface RenderAssets {
    /** Side: client | Area: services | Rust: {@code fn model(&self, id: &Identifier) -> Result<ModelRef, ModelError>;} */
    Object model(Object... args);

    /** Side: client | Area: services | Rust: {@code fn render_pipeline(&self, id: &Identifier) -> Result<RenderPipelineRef, RenderPipelineError>;} */
    Object render_pipeline(Object... args);

    /** Side: client | Area: services | Rust: {@code fn render_type(&self, id: &Identifier) -> Result<RenderTypeRef, RenderTypeError>;} */
    Object render_type(Object... args);

    /** Side: client | Area: services | Rust: {@code fn entity_solid(&self, texture: &Identifier) -> Result<RenderTypeRef, RenderTypeError>;} */
    Object entity_solid(Object... args);

    /** Side: client | Area: services | Rust: {@code fn entity_cutout(&self, texture: &Identifier) -> Result<RenderTypeRef, RenderTypeError>;} */
    Object entity_cutout(Object... args);

    /** Side: client | Area: services | Rust: {@code fn entity_translucent(&self, texture: &Identifier) -> Result<RenderTypeRef, RenderTypeError>;} */
    Object entity_translucent(Object... args);

    /** Side: client | Area: services | Rust: {@code fn compute_pipeline( &self, id: &Identifier, ) -> Result<ComputePipelineRef, ComputePipelineError>;} */
    Object compute_pipeline(Object... args);

    /** Side: client | Area: services | Rust: {@code fn pipeline_modifier( &self, id: &Identifier, ) -> Result<PipelineModifierRef, RenderPipelineError>;} */
    Object pipeline_modifier(Object... args);

    /** Side: client | Area: services | Rust: {@code fn animation(&self, id: &Identifier) -> Option<AnimationHolder>;} */
    Object animation(Object... args);

    /** Side: client | Area: services | Rust: {@code fn block_state_model(&self, state: BlockState) -> Result<ModelRef, ModelError>;} */
    Object block_state_model(Object... args);

    /** Side: client | Area: services | Rust: {@code fn block_state_models(&self, state: BlockState) -> Result<BakedModelKeys<'_>, ModelError>;} */
    Object block_state_models(Object... args);

    /** Side: client | Area: services | Rust: {@code fn baked_model(&self, key: BakedModelKey) -> Result<BakedModelView<'_>, ModelError>;} */
    Object baked_model(Object... args);

    /** Side: client | Area: services | Rust: {@code fn atlas_sprite_pixels( &self, sprite: SpriteRef, ) -> Result<AtlasSpritePixels, AtlasSpriteError>;} */
    Object atlas_sprite_pixels(Object... args);

    /** Side: client | Area: services | Rust: {@code fn shader_pack_block_id(&self, state: BlockState) -> Option<i32>;} */
    Object shader_pack_block_id(Object... args);

    /** Side: client | Area: services | Rust: {@code fn pipeline_pack_bound(&self, pipeline: RenderPipelineRef) -> bool;} */
    Object pipeline_pack_bound(Object... args);
}
