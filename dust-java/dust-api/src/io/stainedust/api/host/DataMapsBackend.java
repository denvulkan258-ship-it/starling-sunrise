package io.stainedust.api.host;

/**
 * Sunrise host area interface: DataMapsBackend (2 methods).
 */
public interface DataMapsBackend {
    /** Side: both | Area: data_maps | Rust: {@code fn data_map_value( &self, registry: &str, entry: &str, map: &str, ) -> Result<Option<&Tag>, DataMapError>;} */
    Object data_map_value(Object... args);

    /** Side: both | Area: data_maps | Rust: {@code fn data_map_entries(&self, registry: &str, map: &str) -> Result<&[(String, Tag)], DataMapError>; }} */
    Object data_map_entries(Object... args);
}
