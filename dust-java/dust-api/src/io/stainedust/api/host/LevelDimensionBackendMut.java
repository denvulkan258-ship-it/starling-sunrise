package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelDimensionBackendMut (3 methods).
 */
public interface LevelDimensionBackendMut {
    /** Side: server | Area: level_dimension | Rust: {@code fn level_register_passage( &mut self, level: LevelRef, passage: Passage, ) -> Result<PassageId, PassageRegistrationError>;} */
    Object level_register_passage(Object... args);

    /** Side: server | Area: level_dimension | Rust: {@code fn level_remove_passage(&mut self, level: LevelRef, id: PassageId) -> bool;} */
    Object level_remove_passage(Object... args);

    /** Side: server | Area: level_dimension | Rust: {@code fn level_find_or_create_portal_exit( &mut self, level: LevelRef, portal_pos: [i32; 3], size: [f64; 2], ) -> Result<PortalExit, PortalError>;} */
    Object level_find_or_create_portal_exit(Object... args);
}
