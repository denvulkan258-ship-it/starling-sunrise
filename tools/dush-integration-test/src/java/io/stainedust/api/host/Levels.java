package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host Levels do Sunrise (espelho DUSH).
 * Side: server. Visit loaded server levels in creation order: the Overworld first, then the other configured levels in registry traversal, then later opens. Return `Break(())` to stop. Without an open w
 * Metodo: visit_levels  |  assinatura: fn visit_levels( &self, visit: &mut dyn FnMut(LevelRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;
 */
@SideAnnotation(Side.SERVER)
public interface Levels extends Host {
    // visit_levels fn visit_levels( &self, visit: &mut dyn FnMut(LevelRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, ServerReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}