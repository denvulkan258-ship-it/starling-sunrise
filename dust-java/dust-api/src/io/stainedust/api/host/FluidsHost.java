package io.stainedust.api.host;

/**
 * Sunrise host area interface: FluidsHost (3 methods).
 */
public interface FluidsHost {
    /** Side: both | Area: fluids | Rust: {@code fn cauldron_content_for_block(&self, block: BlockKey) -> Option<CauldronContent>;} */
    Object cauldron_content_for_block(Object... args);

    /** Side: both | Area: fluids | Rust: {@code fn cauldron_content_for_fluid(&self, fluid: FluidKey) -> Option<CauldronContent>;} */
    Object cauldron_content_for_fluid(Object... args);

    /** Side: both | Area: fluids | Rust: {@code fn cauldron_level(&self, state: BlockState) -> Option<u32>;} */
    Object cauldron_level(Object... args);
}
