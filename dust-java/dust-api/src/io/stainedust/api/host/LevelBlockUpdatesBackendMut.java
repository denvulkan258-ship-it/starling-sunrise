package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelBlockUpdatesBackendMut (6 methods).
 */
public interface LevelBlockUpdatesBackendMut {
    /** Side: server | Area: level_block_updates | Rust: {@code fn level_invalidate_capabilities(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_invalidate_capabilities(Object... args);

    /** Side: server | Area: level_block_updates | Rust: {@code fn level_register_capability_listener( &mut self, at: BlockSide, ) -> Option<( std::sync::Arc<std::sync::atomic::AtomicBool>, std::sync::Arc<std::sync::atomic::AtomicBool>, )>; /// Side: server. /// Send `ServerLevel.destroyBlockProgress` in this level: stages 0..9 show a crack, /// any other stage removes it. A machine uses a stable negative breaker id. /// Inside a transaction, notices wait for the root commit in call order; abort publishes /// no notice. Outside a transaction this executes immediately. True means accepted or /// queued, not already delivered. fn level_set_break_progress( &mut self, level: LevelRef, breaker: i32, pos: [i32; 3], progress: i32, ) -> bool;} */
    Object level_register_capability_listener(Object... args);

    /** Side: server | Area: level_block_updates | Rust: {@code fn level_send_block_updated(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_send_block_updated(Object... args);

    /** Side: server | Area: level_block_updates | Rust: {@code fn level_block_event( &mut self, level: LevelRef, pos: [i32; 3], block: BlockKey, a: i32, b: i32, ) -> bool;} */
    Object level_block_event(Object... args);

    /** Side: server | Area: level_block_updates | Rust: {@code fn level_update_neighbors( &mut self, level: LevelRef, pos: [i32; 3], source: BlockState, update: NeighbourUpdate, ) -> Result<bool, LevelWriteError>;} */
    Object level_update_neighbors(Object... args);

    /** Side: server | Area: level_block_updates | Rust: {@code fn level_neighbor_changed( &mut self, level: LevelRef, pos: [i32; 3], source: BlockState, ) -> Result<bool, LevelWriteError>;} */
    Object level_neighbor_changed(Object... args);
}
