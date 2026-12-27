package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityAirFluidsBackend do Sunrise (espelho DUSH).
 * Side: both. Visits the fluids the entity touched at its last fluid update, with their depths (NeoForge's `IEntityExtension.getFluidTypeHeight`), highest first, water before lava on a tie. `Break(())` 
 * Metodo: entity_visit_fluid_heights  |  assinatura: fn entity_visit_fluid_heights( &self, entity: EntityRef, visit: &mut dyn for<'a> FnMut(&'a str, f64) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;
 */
@SideAnnotation(Side.BOTH)
public interface EntityAirFluidsBackend extends Host {
    // entity_visit_fluid_heights fn entity_visit_fluid_heights( &self, entity: EntityRef, visit: &mut dyn for<'a> FnMut(&'a str, f64) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}