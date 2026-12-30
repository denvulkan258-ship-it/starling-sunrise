package io.stainedust.api.host;

/**
 * Sunrise host area interface: FrameGraphContext (3 methods).
 */
public interface FrameGraphContext {
    /** Side: server | Area: draw | Rust: {@code fn create_transient( &mut self, desc: &RenderTargetDescriptor, ) -> Result<TransientTargetId, RenderTargetError>;} */
    Object create_transient(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn add_pass( &mut self, desc: FramePassDescriptor, record: &mut dyn FnMut(&mut dyn OffscreenDrawContext), ) -> Result<FramePassId, FrameGraphError>;} */
    Object add_pass(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn add_compute_pass( &mut self, desc: ComputePassDescriptor, record: &mut dyn FnMut(&mut dyn ComputeDispatchContext), ) -> Result<FramePassId, FrameGraphError>;} */
    Object add_compute_pass(Object... args);
}
