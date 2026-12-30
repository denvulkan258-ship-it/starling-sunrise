package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientRenderClientBackend (20 methods).
 */
public interface ClientRenderClientBackend {
    /** Side: server | Area: client_render | Rust: {@code fn instance_group_write( &self, group: InstanceGroupRef, first: u32, instances: &[ModelInstance], ) -> Result<(), GroupError>;} */
    Object instance_group_write(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn instance_group_set_len(&self, group: InstanceGroupRef, len: u32) -> Result<(), GroupError>;} */
    Object instance_group_set_len(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn instance_group_set_transform( &self, group: InstanceGroupRef, transform: [f32; 12], ) -> Result<(), GroupError>;} */
    Object instance_group_set_transform(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn instance_group_destroy(&self, group: InstanceGroupRef) -> Result<(), GroupError>;} */
    Object instance_group_destroy(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn prepared_item_destroy(&self, item: PreparedItemRef) -> Result<(), ModelError>;} */
    Object prepared_item_destroy(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn text_mesh_destroy(&self, mesh: TextMeshRef) -> Result<(), TextMeshError>;} */
    Object text_mesh_destroy(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn mesh_write_vertices( &self, mesh: MeshRef, binding: u8, byte_offset: u64, data: &[u8], ) -> Result<(), MeshError>;} */
    Object mesh_write_vertices(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn mesh_write_indices( &self, mesh: MeshRef, byte_offset: u64, data: &[u8], ) -> Result<(), MeshError>;} */
    Object mesh_write_indices(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn mesh_replace(&self, mesh: MeshRef, desc: &MeshDescriptor<'_>) -> Result<(), MeshError>;} */
    Object mesh_replace(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn mesh_release(&self, mesh: MeshRef) -> Result<(), MeshError>;} */
    Object mesh_release(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn uniform_buffer_write( &self, buffer: UniformBufferRef, byte_offset: u32, bytes: &[u8], ) -> Result<(), BufferError>;} */
    Object uniform_buffer_write(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn uniform_buffer_release(&self, buffer: UniformBufferRef) -> Result<(), BufferError>;} */
    Object uniform_buffer_release(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn storage_buffer_write_range( &self, buffer: StorageBufferRef, offset: u64, data: &[u8], ) -> Result<(), BufferError>;} */
    Object storage_buffer_write_range(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn storage_buffer_size(&self, buffer: StorageBufferRef) -> Result<u64, BufferError>;} */
    Object storage_buffer_size(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn storage_buffer_release(&self, buffer: StorageBufferRef) -> Result<(), BufferError>;} */
    Object storage_buffer_release(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn storage_buffer_request_readback( &self, buffer: StorageBufferRef, offset: u64, len: u64, ) -> Result<ReadbackTicket, BufferError>;} */
    Object storage_buffer_request_readback(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn readback_poll(&self, ticket: ReadbackTicket) -> Result<Option<Vec<u8>>, BufferError>;} */
    Object readback_poll(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn readback_release(&self, ticket: ReadbackTicket) -> Result<(), BufferError>;} */
    Object readback_release(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn render_target_resize( &self, target: RenderTargetRef, size: [u32; 2], ) -> Result<(), RenderTargetError>;} */
    Object render_target_resize(Object... args);

    /** Side: server | Area: client_render | Rust: {@code fn render_target_size(&self, target: RenderTargetRef) -> Result<[u32; 2], RenderTargetError>; /// Free a mod-owned offscreen render target and retire the handle; called through /// [`RenderTargetRef::release`]. #[manual_handle] fn render_target_release(&self, target: RenderTargetRef) -> Result<(), RenderTargetError>;} */
    Object render_target_size(Object... args);
}
