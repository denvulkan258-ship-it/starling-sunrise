package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host InstanceGroups do Sunrise (espelho DUSH).
 * Allocate storage for `capacity` copies, initially length zero. Create at setup/reload, not each frame. Visible GPU-routed copies upload each drawn frame. Reload, world close, disabling the owning mod,
 * Metodo: create_group  |  assinatura: fn create_group(&self, model: ModelRef, capacity: u32) -> Result<InstanceGroupRef, GroupError>;
 */
@SideAnnotation(Side.SERVER)
public interface InstanceGroups extends Host {
    // create_group fn create_group(&self, model: ModelRef, capacity: u32) -> Result<InstanceGroupRef, GroupError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}