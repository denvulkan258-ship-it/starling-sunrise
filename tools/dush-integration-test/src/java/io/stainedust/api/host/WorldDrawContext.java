package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host WorldDrawContext do Sunrise (espelho DUSH).
 * Submit a retained group's live copies for this view, with per-view culling and the batch route rules. Each call submits explicitly; repeated submissions of the same group in one view each draw again. 
 * Metodo: draw_instance_group  |  assinatura: fn draw_instance_group(&mut self, group: InstanceGroupRef) -> Result<(), GroupError>;
 */
@SideAnnotation(Side.SERVER)
public interface WorldDrawContext extends Host {
    // draw_instance_group fn draw_instance_group(&mut self, group: InstanceGroupRef) -> Result<(), GroupError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}