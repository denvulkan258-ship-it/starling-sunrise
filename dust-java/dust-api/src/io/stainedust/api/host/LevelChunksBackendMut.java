package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelChunksBackendMut (4 methods).
 */
public interface LevelChunksBackendMut {
    /** Side: server | Area: level_chunks | Rust: {@code fn chunk_resend(&mut self, chunk: ChunkRef) -> Result<(), ChunkRefusal>;} */
    Object chunk_resend(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_load_chunk(&mut self, level: LevelRef, pos: [i32; 2]) -> Result<(), ChunkLoadError>;} */
    Object level_load_chunk(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_request_chunk( &mut self, level: LevelRef, pos: [i32; 2], ) -> Result<ChunkRequestRef, ChunkLoadError>;} */
    Object level_request_chunk(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_drain_chunk_requests(&mut self, level: LevelRef) -> Option<Vec<CompletedChunkRequest>>; /// Side: server. /// Cancels a pending (or undrained) request owned by the calling mod and releases its /// level-33 ticket immediately. Returns `true` if the request was still active. #[manual_handle] fn chunk_request_cancel(&mut self, request: ChunkRequestRef) -> bool;} */
    Object level_drain_chunk_requests(Object... args);
}
