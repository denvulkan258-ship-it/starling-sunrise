package io.stainedust.api.host;

/**
 * Sunrise host area interface: BlockEntityDrawContext (33 methods).
 */
public interface BlockEntityDrawContext {
    /** Side: server | Area: draw | Rust: {@code fn push(&mut self);} */
    Object push(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn pop(&mut self);} */
    Object pop(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn translate(&mut self, by: [f32; 3]);} */
    Object translate(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn rotate_about(&mut self, axis: [f32; 3], degrees: f32, pivot: [f32; 3]);} */
    Object rotate_about(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn scale(&mut self, by: [f32; 3]);} */
    Object scale(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn keep(&mut self);} */
    Object keep(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn view(&self) -> &WorldRenderView<'_>;} */
    Object view(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn partial(&self) -> f32;} */
    Object partial(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn game_time(&self) -> i64;} */
    Object game_time(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn animation_time(&self) -> f64;} */
    Object animation_time(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn light(&self) -> u32;} */
    Object light(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn set_light(&mut self, light: u32);} */
    Object set_light(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn level_light(&mut self);} */
    Object level_light(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn unlit(&mut self, on: bool);} */
    Object unlit(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn crumbling_stage(&self) -> Option<u8>;} */
    Object crumbling_stage(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn crumbling(&mut self, on: bool);} */
    Object crumbling(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn quad(&mut self, sprite: &str, corners: [[f32; 3]; 4], uv: [f32; 4], tint: u32) -> bool;} */
    Object quad(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn textured_quad( &mut self, render_type: RenderTypeRef, corners: [[f32; 3]; 4], uv: [[f32; 2]; 4], tint: u32, ) -> bool;} */
    Object textured_quad(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn cube( &mut self, from: [f32; 3], to: [f32; 3], faces: [Option<CubeFace<'_>>; 6], tint: u32, ) -> bool;} */
    Object cube(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn block(&mut self, state: BlockState) -> bool;} */
    Object block(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn item( &mut self, stack: &ItemStack, display: ItemDisplayContext, owner_yaw: Option<f32>, seed: i32, ) -> bool;} */
    Object item(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn item_tinted( &mut self, stack: &ItemStack, display: ItemDisplayContext, owner_yaw: Option<f32>, seed: i32, argb: u32, ) -> bool;} */
    Object item_tinted(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn spin(&mut self, axis: [f32; 3], pivot: [f32; 3], degrees_per_tick: f32, phase: f32);} */
    Object spin(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn still(&mut self);} */
    Object still(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn model(&mut self, model: ModelRef, tint: u32) -> Result<(), ModelError>;} */
    Object model(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn terrain_model( &mut self, model: ModelRef, options: TerrainModelOptions<'_>, ) -> Result<(), ModelError>;} */
    Object terrain_model(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text( &mut self, text: &Text, at: [f32; 2], color: u32, glowing: bool, outline: Option<u32>, ) -> Result<f32, TextFormError>;} */
    Object text(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text_width(&self, text: &Text) -> f32;} */
    Object text_width(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn model_part(&mut self, part: &ModelPart, sprite: &str, tint: u32) -> bool;} */
    Object model_part(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn instance_group(&mut self, group: InstanceGroupRef) -> Result<(), GroupError>;} */
    Object instance_group(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn prepared_item(&mut self, item: PreparedItemRef) -> Result<(), ModelError>;} */
    Object prepared_item(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn fluid_box(&mut self, stack: &FluidStack, bounds: [f32; 6], options: FluidBoxOptions);} */
    Object fluid_box(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn block_entity(&mut self, entity: &SceneBlockEntity) -> Result<(), BlockEntityDrawRefusal>;} */
    Object block_entity(Object... args);
}
