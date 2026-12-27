package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientRenderClientBackend do Sunrise (espelho DUSH).
 * Atomically overwrite retained model copies; called through [`InstanceGroupRef::write`].
 * Metodo: instance_group_write  |  assinatura: fn instance_group_write( &self, group: InstanceGroupRef, first: u32, instances: &[ModelInstance], ) -> Result<(), GroupError>;
 */
@SideAnnotation(Side.SERVER)
public interface ClientRenderClientBackend extends Host {
    // instance_group_write fn instance_group_write( &self, group: InstanceGroupRef, first: u32, instances: &[ModelInstance], ) -> Result<(), GroupError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}