package io.stainedust.api.host;

/**
 * Sunrise host area interface: FluidsServerHost (1 methods).
 */
public interface FluidsServerHost {
    /** Side: server | Area: fluids | Rust: {@code fn fluid_interaction_result( &self, source: FluidState, neighbour: BlockState, below: BlockState, ) -> Option<BlockState>;} */
    Object fluid_interaction_result(Object... args);
}
