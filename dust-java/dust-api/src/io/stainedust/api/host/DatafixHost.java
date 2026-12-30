package io.stainedust.api.host;

/**
 * Sunrise host area interface: DatafixHost (1 methods).
 */
public interface DatafixHost {
    /** Side: both | Area: datafix | Rust: {@code fn upgrade_nbt( &self, _kind: NbtDataType, _data_version: i32, _nbt: Compound, ) -> Result<Compound, NbtUpgradeError>;} */
    Object upgrade_nbt(Object... args);
}
