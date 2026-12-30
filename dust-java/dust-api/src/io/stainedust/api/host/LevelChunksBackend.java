package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelChunksBackend (13 methods).
 */
public interface LevelChunksBackend {
    /** Side: server | Area: level_chunks | Rust: {@code fn level_chunk_ref(&self, level: LevelRef, pos: [i32; 2]) -> Option<ChunkRef>;} */
    Object level_chunk_ref(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn chunk_loaded(&self, chunk: ChunkRef) -> bool;} */
    Object chunk_loaded(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn chunk_status(&self, chunk: ChunkRef) -> Option<ChunkStatus>;} */
    Object chunk_status(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn chunk_is_slime_chunk(&self, chunk: ChunkRef) -> Option<bool>;} */
    Object chunk_is_slime_chunk(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn chunk_sections_with_block(&self, chunk: ChunkRef, block: BlockKey) -> Option<Vec<i32>>;} */
    Object chunk_sections_with_block(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn chunk_visit_watchers( &self, chunk: ChunkRef, visit: &mut dyn FnMut(PlayerRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object chunk_visit_watchers(Object... args);

    /** Side: both | Area: level_chunks | Rust: {@code fn level_is_loaded(&self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_is_loaded(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_visit_loaded_chunks( &self, level: LevelRef, visit: &mut dyn FnMut(ChunkRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_loaded_chunks(Object... args);

    /** Side: both | Area: level_chunks | Rust: {@code fn level_visit_surface_heights( &self, level: LevelRef, columns: &[(i32, i32)], heightmap: Heightmap, visit: &mut dyn FnMut((i32, i32), Option<i32>) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_surface_heights(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_visit_columns( &self, level: LevelRef, columns: &[(i32, i32)], heightmap: Heightmap, range: (u32, u32), visit: &mut dyn for<'a> FnMut( (i32, i32), Option<ColumnSlice<'a>>, ) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_columns(Object... args);

    /** Side: both | Area: level_chunks | Rust: {@code fn chunk_snapshot(&self, chunk: ChunkRef) -> Option<ChunkSnapshot>;} */
    Object chunk_snapshot(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_saved_chunk_reader(&self, level: LevelRef) -> Option<SavedChunkReader>;} */
    Object level_saved_chunk_reader(Object... args);

    /** Side: server | Area: level_chunks | Rust: {@code fn level_detached_generator(&self, level: LevelRef) -> Option<DetachedChunkGenerator>;} */
    Object level_detached_generator(Object... args);
}
