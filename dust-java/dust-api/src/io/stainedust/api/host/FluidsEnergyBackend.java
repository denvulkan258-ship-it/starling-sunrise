package io.stainedust.api.host;

/**
 * Sunrise host area interface: FluidsEnergyBackend (5 methods).
 */
public interface FluidsEnergyBackend {
    /** Side: server | Area: fluids_energy | Rust: {@code fn energy_amount(&self, at: BlockSide) -> Option<u32>;} */
    Object energy_amount(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn energy_capacity(&self, at: BlockSide) -> u32;} */
    Object energy_capacity(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn fluid_tank_count(&self, at: BlockSide) -> Option<usize>;} */
    Object fluid_tank_count(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn fluid_tank(&self, at: BlockSide, tank: usize) -> Option<FluidStack>;} */
    Object fluid_tank(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn fluid_tank_capacity(&self, at: BlockSide, tank: usize, fluid: Option<&FluidStack>) -> u32;} */
    Object fluid_tank_capacity(Object... args);
}
