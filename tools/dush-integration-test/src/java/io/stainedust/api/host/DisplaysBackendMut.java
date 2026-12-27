package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DisplaysBackendMut do Sunrise (espelho DUSH).
 * Side: server. `Display.setTransformation` writes the four components as given and does not normalize or reject quaternions. This returns false if the display is unavailable. The NBT transformation cod
 * Metodo: display_set_transformation  |  assinatura: fn display_set_transformation( &mut self, display: DisplayRef, transformation: Transformation, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface DisplaysBackendMut extends Host {
    // display_set_transformation fn display_set_transformation( &mut self, display: DisplayRef, transformation: Transformation, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}