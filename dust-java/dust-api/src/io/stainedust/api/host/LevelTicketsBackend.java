package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTicketsBackend (4 methods).
 */
public interface LevelTicketsBackend {
    /** Side: server | Area: level_tickets | Rust: {@code fn level_has_water_ticket(&self, level: LevelRef, pos: [i32; 3]) -> bool;} */
    Object level_has_water_ticket(Object... args);

    /** Side: server | Area: level_tickets | Rust: {@code fn chunk_forced(&self, chunk: ChunkRef) -> Option<bool>;} */
    Object chunk_forced(Object... args);

    /** Side: server | Area: level_tickets | Rust: {@code fn level_visit_forced_chunks( &self, level: LevelRef, visit: &mut dyn FnMut([i32; 2]) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_forced_chunks(Object... args);

    /** Side: server | Area: level_tickets | Rust: {@code fn level_visit_mod_forced_chunks( &self, level: LevelRef, controller: TicketController, visit: &mut dyn FnMut(TicketOwner, [i32; 2], bool) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;} */
    Object level_visit_mod_forced_chunks(Object... args);
}
