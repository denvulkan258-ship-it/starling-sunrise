package io.stainedust.api.host;

/**
 * Sunrise host area interface: ResourcesHost (3 methods).
 */
public interface ResourcesHost {
    /** Side: both | Area: resources | Rust: {@code fn open_resource( &self, pack_type: PackType, identifier: &Identifier, ) -> Result<Option<Box<dyn std::io::Read + '_>>, ResourceOpenError>;} */
    Object open_resource(Object... args);

    /** Side: both | Area: resources | Rust: {@code fn resource_stack(&self, pack_type: PackType, identifier: &Identifier) -> Vec<Vec<u8>>;} */
    Object resource_stack(Object... args);

    /** Side: both | Area: resources | Rust: {@code fn list_resources(&self, pack_type: PackType, directory: &str, suffix: &str) -> Vec<Identifier>; }} */
    Object list_resources(Object... args);
}
