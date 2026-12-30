package io.stainedust.api.host;

/**
 * Sunrise host area interface: FluidsEnergyBackendMut (7 methods).
 */
public interface FluidsEnergyBackendMut {
    /** Side: server | Area: fluids_energy | Rust: {@code fn energy_insert(&mut self, at: BlockSide, amount: u32, tx: &TransactionContext) -> u32;} */
    Object energy_insert(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn energy_extract(&mut self, at: BlockSide, amount: u32, tx: &TransactionContext) -> u32;} */
    Object energy_extract(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn fluid_tank_insert( &mut self, at: BlockSide, tank: usize, fluid: FluidStack, tx: &TransactionContext, ) -> Option<FluidStack>;} */
    Object fluid_tank_insert(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn fluid_tank_extract( &mut self, at: BlockSide, tank: usize, max: u32, tx: &TransactionContext, ) -> Option<FluidStack>;} */
    Object fluid_tank_extract(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn level_pickup_fluid( &mut self, level: LevelRef, pos: [i32; 3], player: Option<PlayerRef>, tx: &TransactionContext, ) -> Result<Option<FluidStack>, TransactionError<()>>;} */
    Object level_pickup_fluid(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn level_place_fluid( &mut self, level: LevelRef, pos: [i32; 3], fluid: FluidKey, player: Option<PlayerRef>, validate: bool, tx: &TransactionContext, ) -> Result<bool, TransactionError<()>>;} */
    Object level_place_fluid(Object... args);

    /** Side: server | Area: fluids_energy | Rust: {@code fn level_play_fluid_effects( &mut self, level: LevelRef, pos: [i32; 3], fluid: FluidKey, pickup: bool, player: Option<PlayerRef>, tx: &TransactionContext, ) -> Result<bool, TransactionError<()>>;} */
    Object level_play_fluid_effects(Object... args);
}
