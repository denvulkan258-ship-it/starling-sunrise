package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host WorldPassDrawContext do Sunrise (espelho DUSH).
 * Draw a batch returned by `PrepareRenderBuffersContext`. A batch for another view or stage is refused, leaving the current pass unchanged.
 * Metodo: draw  |  assinatura: fn draw(&mut self, batch: PreparedWorldDraw) -> Result<(), PreparedWorldDrawError>;
 */
@SideAnnotation(Side.SERVER)
public interface WorldPassDrawContext extends Host {
    // draw fn draw(&mut self, batch: PreparedWorldDraw) -> Result<(), PreparedWorldDrawError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}