package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientInputClientBackendMut (5 methods).
 */
public interface ClientInputClientBackendMut {
    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping_set_down( &mut self, mapping: VanillaKeyMappingRef, down: bool, ) -> Result<(), MappingError>;} */
    Object vanilla_key_mapping_set_down(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping_click( &mut self, mapping: VanillaKeyMappingRef, ) -> Result<(), MappingError>;} */
    Object vanilla_key_mapping_click(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn mod_key_mapping_consume_click( &mut self, mapping: ModKeyMappingRef, ) -> Result<bool, ModKeyRefusal>;} */
    Object mod_key_mapping_consume_click(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn mod_key_mapping_set_binding( &mut self, mapping: ModKeyMappingRef, key: &str, modifiers: ClientModifiers, ) -> Result<(), ModKeyRefusal>;} */
    Object mod_key_mapping_set_binding(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn mod_key_mapping_reset_binding( &mut self, mapping: ModKeyMappingRef, ) -> Result<(), ModKeyRefusal>;} */
    Object mod_key_mapping_reset_binding(Object... args);
}
