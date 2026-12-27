package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelFluidsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Run the flow step of the fluid at `pos` now (`FluidState.tick`, which `ServerLevel.tickFluid` calls for a due fluid tick): the fluid levels, spreads and schedules its next step with the 
 * Metodo: level_fluid_tick  |  assinatura: fn level_fluid_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelFluidsBackendMut extends Host {
    // level_fluid_tick fn level_fluid_tick(&mut self, level: LevelRef, pos: [i32; 3]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}