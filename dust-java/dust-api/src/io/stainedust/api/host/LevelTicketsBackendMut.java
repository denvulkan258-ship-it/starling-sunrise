package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelTicketsBackendMut (4 methods).
 */
public interface LevelTicketsBackendMut {
    /** Side: server | Area: level_tickets | Rust: {@code fn level_add_water_ticket( &mut self, level: LevelRef, min: [i32; 3], max: [i32; 3], ) -> Option<WaterTicket>;} */
    Object level_add_water_ticket(Object... args);

    /** Side: server | Area: level_tickets | Rust: {@code fn water_ticket_remove(&mut self, water_ticket: WaterTicket) -> bool;} */
    Object water_ticket_remove(Object... args);

    /** Side: server | Area: level_tickets | Rust: {@code fn chunk_set_forced(&mut self, chunk: ChunkRef, forced: bool) -> bool;} */
    Object chunk_set_forced(Object... args);

    /** Side: server | Area: level_tickets | Rust: {@code fn chunk_set_mod_forced( &mut self, chunk: ChunkRef, controller: TicketController, owner: TicketOwner, forced: bool, natural_spawning: bool, ) -> bool;} */
    Object chunk_set_mod_forced(Object... args);
}
