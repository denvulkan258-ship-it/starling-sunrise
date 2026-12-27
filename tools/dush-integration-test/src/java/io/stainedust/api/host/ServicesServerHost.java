package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ServicesServerHost do Sunrise (espelho DUSH).
 * The commands service.
 * Metodo: commands  |  assinatura: fn commands(&mut self) -> &mut dyn Commands;
 */
@SideAnnotation(Side.SERVER)
public interface ServicesServerHost extends Host {
    // commands fn commands(&mut self) -> &mut dyn Commands;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}