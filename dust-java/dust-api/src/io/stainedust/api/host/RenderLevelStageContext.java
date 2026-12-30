package io.stainedust.api.host;

/**
 * Sunrise host area interface: RenderLevelStageContext (4 methods).
 */
public interface RenderLevelStageContext {
    /** Side: server | Area: draw | Rust: {@code fn pass(&mut self) -> StagePass<'_>;} */
    Object pass(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn has_render_pass(&self) -> bool;} */
    Object has_render_pass(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn world_pass(&mut self) -> Option<&mut dyn WorldPassDrawContext>;} */
    Object world_pass(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn oit_pass(&mut self) -> Option<(OitStage, &mut dyn WorldOitPassDrawContext)>;} */
    Object oit_pass(Object... args);
}
