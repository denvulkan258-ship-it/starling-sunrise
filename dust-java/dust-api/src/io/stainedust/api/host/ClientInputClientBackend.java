package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientInputClientBackend (7 methods).
 */
public interface ClientInputClientBackend {
    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping_binding( &self, mapping: VanillaKeyMappingRef, ) -> Result<&str, MappingError>;} */
    Object vanilla_key_mapping_binding(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping_is_down( &self, mapping: VanillaKeyMappingRef, ) -> Result<bool, MappingError>;} */
    Object vanilla_key_mapping_is_down(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping_physical_down( &self, mapping: VanillaKeyMappingRef, ) -> Result<bool, MappingError>;} */
    Object vanilla_key_mapping_physical_down(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping_translated_key_message( &self, mapping: VanillaKeyMappingRef, ) -> Result<Text, MappingError>;} */
    Object vanilla_key_mapping_translated_key_message(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn mod_key_mapping_binding( &self, mapping: ModKeyMappingRef, ) -> Result<(&str, ClientModifiers), ModKeyRefusal>;} */
    Object mod_key_mapping_binding(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn mod_key_mapping_is_down(&self, mapping: ModKeyMappingRef) -> Result<bool, ModKeyRefusal>;} */
    Object mod_key_mapping_is_down(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn mod_key_mapping_translated_key_message( &self, mapping: ModKeyMappingRef, ) -> Result<Text, MappingError>;} */
    Object mod_key_mapping_translated_key_message(Object... args);
}
