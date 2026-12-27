package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelFluidsBackend do Sunrise (espelho DUSH).
 * Side: both. `FluidState.getFlow` at `pos`: the current that pushes an entity there, after the `fluid_flow` hook, as entities feel it. Zero where no fluid flows. None as for `block_state`.
 * Metodo: level_fluid_flow  |  assinatura: fn level_fluid_flow(&self, level: LevelRef, pos: [i32; 3]) -> Option<Vec3>;
 */
@SideAnnotation(Side.BOTH)
public interface LevelFluidsBackend extends Host {
    // level_fluid_flow fn level_fluid_flow(&self, level: LevelRef, pos: [i32; 3]) -> Option<Vec3>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}